package dev.anilbeesetti.nextplayer.baselineprofile

import androidx.benchmark.macro.MacrobenchmarkScope
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Direction
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until

private const val MEDIA_LIST_TAG = "media_list"
private const val TIMEOUT_MS = 10_000L
private const val NAVIGATION_TIMEOUT_MS = 2_000L
private const val PLAYBACK_MS = 3_000L

/** Waits for the video picker list, which is the app's home screen once media is available. */
fun MacrobenchmarkScope.waitForMediaList(): UiObject2 = checkNotNull(
    device.wait(
        Until.findObject(By.res(MEDIA_LIST_TAG)),
        TIMEOUT_MS,
    ),
) {
    "Media list not found. Is the storage permission granted and a video present?"
}

/** Flings the media list down and back up. */
fun MacrobenchmarkScope.scrollMediaList() {
    val list = waitForMediaList()
    list.setGestureMargin(device.displayWidth / 5)
    list.fling(Direction.DOWN)
    device.waitForIdle()
    list.fling(Direction.UP)
    device.waitForIdle()
}

/** Opens the first folder shown in the media list. */
fun MacrobenchmarkScope.openFirstFolder() {
    waitForMediaList().findObject(By.clickable(true)).click()
    device.waitForIdle()
}

/**
 * Drills into the first item of the list until the player replaces the picker. Folders are opened
 * level by level; the list tag disappears once a video is opened in the player.
 */
fun MacrobenchmarkScope.openFirstVideo() {
    repeat(times = 4) {
        waitForMediaList().findObject(By.clickable(true)).click()
        if (device.wait(
                Until.gone(By.res(MEDIA_LIST_TAG)),
                NAVIGATION_TIMEOUT_MS,
            )
        ) {
            return
        }
    }
    error("Could not reach the player from the media list")
}

/** Lets the video play for a moment and toggles the on-screen controls. */
fun MacrobenchmarkScope.interactWithPlayer() {
    Thread.sleep(PLAYBACK_MS)
    val centerX = device.displayWidth / 2
    val centerY = device.displayHeight / 2
    device.click(
        centerX,
        centerY,
    )
    device.waitForIdle()
    device.click(
        centerX,
        centerY,
    )
    device.waitForIdle()
}
