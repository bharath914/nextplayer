package com.bharath.fastplayer.core.media

import com.bharath.fastplayer.core.common.di.DispatchersModule
import com.bharath.fastplayer.core.database.DatabaseModule
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module

@Module(includes = [DatabaseModule::class, DispatchersModule::class])
@ComponentScan
class MediaModule
