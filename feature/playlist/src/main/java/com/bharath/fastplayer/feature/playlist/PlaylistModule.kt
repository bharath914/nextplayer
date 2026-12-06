package com.bharath.fastplayer.feature.playlist

import com.bharath.fastplayer.core.domain.DomainModule
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module

@Module(includes = [DomainModule::class])
@ComponentScan
class PlaylistModule
