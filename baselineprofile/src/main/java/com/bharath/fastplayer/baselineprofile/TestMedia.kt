package dev.anilbeesetti.nextplayer.baselineprofile

import android.content.ContentValues
import android.content.Context
import android.media.Image
import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaFormat
import android.media.MediaMuxer
import android.os.Build
import android.provider.MediaStore
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import java.io.File

/** Application id of the app under test, passed in by baselineprofile/build.gradle.kts. */
val TARGET_PACKAGE: String
    get() = checkNotNull(InstrumentationRegistry.getArguments().getString("targetAppId")) {
        "targetAppId instrumentation argument is missing"
    }

/**
 * Prepares the device for the journeys and benchmarks: grants the storage permission and makes
 * sure a few small, generated videos exist so the picker and player have something to show.
 */
object TestMedia {

    private const val RELATIVE_PATH = "Movies/NextPlayerBenchmark"
    private const val VIDEO_COUNT = 3
    private const val WIDTH = 320
    private const val HEIGHT = 240
    private const val FRAME_RATE = 15
    private const val DURATION_SECONDS = 20
    private const val TIMEOUT_US = 10_000L

    fun prepare() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        grantStoragePermission(UiDevice.getInstance(instrumentation))
        createVideosIfMissing(instrumentation.targetContext)
    }

    private fun grantStoragePermission(device: UiDevice) {
        val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            "android.permission.READ_MEDIA_VIDEO"
        } else {
            "android.permission.READ_EXTERNAL_STORAGE"
        }
        device.executeShellCommand("pm grant $TARGET_PACKAGE $permission")
    }

    private fun createVideosIfMissing(context: Context) {
        check(Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            "Generating test videos needs MediaStore RELATIVE_PATH (API 29+)"
        }
        val resolver = context.contentResolver
        val collection = MediaStore.Video.Media.EXTERNAL_CONTENT_URI
        val existing = resolver.query(
            collection,
            arrayOf(MediaStore.Video.Media._ID),
            "${MediaStore.Video.Media.RELATIVE_PATH} LIKE ?",
            arrayOf("$RELATIVE_PATH/%"),
            null,
        )?.use { it.count } ?: 0
        if (existing >= VIDEO_COUNT) return

        val encoded = File(
            context.cacheDir,
            "sample.mp4",
        ).also(::encodeSampleVideo)
        repeat(VIDEO_COUNT) { index ->
            val values = ContentValues().apply {
                put(
                    MediaStore.Video.Media.DISPLAY_NAME,
                    "sample_${index + 1}.mp4",
                )
                put(
                    MediaStore.Video.Media.MIME_TYPE,
                    "video/mp4",
                )
                put(
                    MediaStore.Video.Media.RELATIVE_PATH,
                    RELATIVE_PATH,
                )
            }
            val uri = checkNotNull(
                resolver.insert(
                    collection,
                    values,
                ),
            ) {
                "Could not insert sample video into MediaStore"
            }
            resolver.openOutputStream(uri)!!.use { output ->
                encoded.inputStream().use { it.copyTo(output) }
            }
        }
        encoded.delete()
    }

    /** Encodes a small moving gradient as H.264 in MP4, about 100 KB for the whole clip. */
    private fun encodeSampleVideo(output: File) {
        val format = MediaFormat.createVideoFormat(
            MediaFormat.MIMETYPE_VIDEO_AVC,
            WIDTH,
            HEIGHT,
        )
            .apply {
                setInteger(
                    MediaFormat.KEY_COLOR_FORMAT,
                    MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420Flexible,
                )
                setInteger(
                    MediaFormat.KEY_BIT_RATE,
                    150_000,
                )
                setInteger(
                    MediaFormat.KEY_FRAME_RATE,
                    FRAME_RATE,
                )
                setInteger(
                    MediaFormat.KEY_I_FRAME_INTERVAL,
                    1,
                )
            }
        val codec = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_VIDEO_AVC)
        codec.configure(
            format,
            null,
            null,
            MediaCodec.CONFIGURE_FLAG_ENCODE,
        )
        codec.start()
        val muxer = MediaMuxer(
            output.path,
            MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4,
        )

        val totalFrames = FRAME_RATE * DURATION_SECONDS
        val info = MediaCodec.BufferInfo()
        var track = -1
        var frame = 0
        var inputDone = false
        var outputDone = false
        while (!outputDone) {
            if (!inputDone) {
                val inputIndex = codec.dequeueInputBuffer(TIMEOUT_US)
                if (inputIndex >= 0) {
                    val presentationUs = frame * 1_000_000L / FRAME_RATE
                    if (frame == totalFrames) {
                        codec.queueInputBuffer(
                            inputIndex,
                            0,
                            0,
                            presentationUs,
                            MediaCodec.BUFFER_FLAG_END_OF_STREAM,
                        )
                        inputDone = true
                    } else {
                        fillFrame(
                            codec.getInputImage(inputIndex)!!,
                            frame,
                        )
                        codec.queueInputBuffer(
                            inputIndex,
                            0,
                            WIDTH * HEIGHT * 3 / 2,
                            presentationUs,
                            0,
                        )
                        frame++
                    }
                }
            }
            val outputIndex = codec.dequeueOutputBuffer(
                info,
                TIMEOUT_US,
            )
            when {
                outputIndex == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> {
                    track = muxer.addTrack(codec.outputFormat)
                    muxer.start()
                }

                outputIndex >= 0 -> {
                    val isConfig = info.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG != 0
                    if (!isConfig && info.size > 0) {
                        muxer.writeSampleData(
                            track,
                            codec.getOutputBuffer(outputIndex)!!,
                            info,
                        )
                    }
                    codec.releaseOutputBuffer(
                        outputIndex,
                        false,
                    )
                    outputDone = info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0
                }
            }
        }
        codec.stop()
        codec.release()
        muxer.stop()
        muxer.release()
    }

    private fun fillFrame(image: Image, frame: Int) {
        image.planes.forEachIndexed { planeIndex, plane ->
            val width = if (planeIndex == 0) WIDTH else WIDTH / 2
            val height = if (planeIndex == 0) HEIGHT else HEIGHT / 2
            for (y in 0 until height) {
                for (x in 0 until width) {
                    val value = when (planeIndex) {
                        0 -> (x + y + frame * 4) and 0xFF
                        1 -> 96 + (frame and 0x3F)
                        else -> 160
                    }
                    plane.buffer.put(
                        y * plane.rowStride + x * plane.pixelStride,
                        value.toByte(),
                    )
                }
            }
        }
    }
}
