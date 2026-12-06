package dev.anilbeesetti.nextplayer.baselineprofile

import androidx.benchmark.macro.junit4.BaselineProfileRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Generates the baseline profile for the app's critical user journeys.
 *
 * Run `./gradlew :app:generateBaselineProfile` to regenerate the profile in
 * `app/src/main/generated/baselineProfiles`.
 */
@RunWith(AndroidJUnit4::class)
class BaselineProfileGenerator {

    @get:Rule
    val rule = BaselineProfileRule()

    @Before
    fun setUp() = TestMedia.prepare()

    @Test
    fun startup() = rule.collect(
        packageName = TARGET_PACKAGE,
        includeInStartupProfile = true,
    ) {
        pressHome()
        startActivityAndWait()
        waitForMediaList()
    }

    @Test
    fun browseFoldersAndVideos() = rule.collect(packageName = TARGET_PACKAGE) {
        pressHome()
        startActivityAndWait()
        scrollMediaList()
        openFirstFolder()
        scrollMediaList()
    }

    @Test
    fun playVideo() = rule.collect(packageName = TARGET_PACKAGE) {
        pressHome()
        startActivityAndWait()
        openFirstVideo()
        interactWithPlayer()
        device.pressBack()
        waitForMediaList()
    }
}
