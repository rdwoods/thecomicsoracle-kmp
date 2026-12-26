package com.rwoods.thecomicsoracle.di

import com.rwoods.thecomicsoracle.data.remote.AppCheckTokenProvider
import com.rwoods.thecomicsoracle.data.remote.NoOpAppCheckTokenProvider
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    // TODO: Replace with a Firebase App Check (App Attest / Debug) implementation once GoogleService-Info.plist is configured.
    single<AppCheckTokenProvider> { NoOpAppCheckTokenProvider() }
}
