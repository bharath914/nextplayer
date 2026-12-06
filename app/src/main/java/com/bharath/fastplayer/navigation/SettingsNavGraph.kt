package com.bharath.fastplayer.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.bharath.fastplayer.settings.Setting
import com.bharath.fastplayer.settings.navigation.aboutPreferencesEntry
import com.bharath.fastplayer.settings.navigation.appearancePreferencesEntry
import com.bharath.fastplayer.settings.navigation.audioPreferencesEntry
import com.bharath.fastplayer.settings.navigation.folderPreferencesEntry
import com.bharath.fastplayer.settings.navigation.generalPreferencesEntry
import com.bharath.fastplayer.settings.navigation.gesturePreferencesEntry
import com.bharath.fastplayer.settings.navigation.librariesEntry
import com.bharath.fastplayer.settings.navigation.mediaLibraryPreferencesEntry
import com.bharath.fastplayer.settings.navigation.navigateToAboutPreferences
import com.bharath.fastplayer.settings.navigation.navigateToAppearancePreferences
import com.bharath.fastplayer.settings.navigation.navigateToAudioPreferences
import com.bharath.fastplayer.settings.navigation.navigateToFolderPreferencesScreen
import com.bharath.fastplayer.settings.navigation.navigateToGeneralPreferences
import com.bharath.fastplayer.settings.navigation.navigateToGesturePreferences
import com.bharath.fastplayer.settings.navigation.navigateToLibraries
import com.bharath.fastplayer.settings.navigation.navigateToMediaLibraryPreferencesScreen
import com.bharath.fastplayer.settings.navigation.navigateToPlayerPreferences
import com.bharath.fastplayer.settings.navigation.navigateToSubtitlePreferences
import com.bharath.fastplayer.settings.navigation.navigateToThumbnailPreferencesScreen
import com.bharath.fastplayer.settings.navigation.playerPreferencesEntry
import com.bharath.fastplayer.settings.navigation.settingsEntry
import com.bharath.fastplayer.settings.navigation.subtitlePreferencesEntry
import com.bharath.fastplayer.settings.navigation.thumbnailPreferencesEntry

fun EntryProviderScope<NavKey>.settingsNavGraph(backStack: NavBackStack<NavKey>) {
    settingsEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
        onItemClick = { setting ->
            when (setting) {
                Setting.APPEARANCE -> backStack.navigateToAppearancePreferences()
                Setting.MEDIA_LIBRARY -> backStack.navigateToMediaLibraryPreferencesScreen()
                Setting.PLAYER -> backStack.navigateToPlayerPreferences()
                Setting.GESTURES -> backStack.navigateToGesturePreferences()
                Setting.AUDIO -> backStack.navigateToAudioPreferences()
                Setting.SUBTITLE -> backStack.navigateToSubtitlePreferences()
                Setting.GENERAL -> backStack.navigateToGeneralPreferences()
                Setting.ABOUT -> backStack.navigateToAboutPreferences()
            }
        },
    )
    appearancePreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    mediaLibraryPreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
        onFolderSettingClick = backStack::navigateToFolderPreferencesScreen,
        onThumbnailSettingClick = backStack::navigateToThumbnailPreferencesScreen,
    )
    thumbnailPreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    folderPreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    playerPreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    gesturePreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    audioPreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    subtitlePreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    generalPreferencesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    aboutPreferencesEntry(
        onLibrariesClick = backStack::navigateToLibraries,
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
    librariesEntry(
        onNavigateUp = { backStack.removeLastIfNotRoot() },
    )
}
