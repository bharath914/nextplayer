package com.bharath.fastplayer.feature.videopicker.screens

import com.bharath.fastplayer.core.model.Folder

sealed interface MediaState {
    data object Loading : MediaState
    data class Success(val data: Folder?) : MediaState
}
