package com.rwoods.thecomicsoracle.di

import com.rwoods.thecomicsoracle.data.remote.AppCheckTokenProvider
import com.rwoods.thecomicsoracle.data.remote.NoOpAppCheckTokenProvider
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    // Overridden by FirebaseAppCheckTokenProvider in androidApp's ComicsOracleApplication
    // so debugImplementation(firebase-appcheck-debug) stays scoped to debug APK builds.
    single<AppCheckTokenProvider> { NoOpAppCheckTokenProvider() }
}
