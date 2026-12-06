package com.bharath.fastplayer.core.data.mappers

import com.bharath.fastplayer.core.media.services.MediaFolder
import com.bharath.fastplayer.core.model.Folder

internal fun MediaFolder.toFolder() = Folder(
    name = name,
    path = path,
    dateModified = dateModified,
    totalSize = totalSize,
    totalDuration = totalDuration,
    videosCount = videosCount,
    foldersCount = foldersCount,
)
