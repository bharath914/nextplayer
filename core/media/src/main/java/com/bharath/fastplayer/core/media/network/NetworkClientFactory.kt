package com.bharath.fastplayer.core.media.network

import com.bharath.fastplayer.core.model.NetworkConnection

fun interface NetworkClientFactory {
    fun create(connection: NetworkConnection): NetworkClient
}
