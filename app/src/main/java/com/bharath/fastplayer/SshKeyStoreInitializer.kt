package com.bharath.fastplayer

import com.bharath.fastplayer.core.data.repository.NetworkConnectionRepository
import com.bharath.fastplayer.core.media.network.keys.SshKeyStore
import com.bharath.fastplayer.core.model.NetworkAuthentication
import com.bharath.fastplayer.core.model.NetworkProtocol
import kotlinx.coroutines.flow.first

internal suspend fun initializeSshKeyStore(
    repository: NetworkConnectionRepository,
    sshKeyStore: SshKeyStore,
) {
    val referencedFileNames = try {
        repository.getConnections().first()
            .asSequence()
            .filter { connection ->
                connection.protocol == NetworkProtocol.SFTP &&
                    connection.authentication == NetworkAuthentication.SSH_KEY
            }
            .mapNotNull { connection ->
                connection.privateKeyFileName.trim()
                    .takeIf(predicate = SshKeyStore::isValidFileName)
            }
            .toSet()
    } catch (_: Throwable) {
        null
    }
    sshKeyStore.initialize(referencedFileNames = referencedFileNames)
}
