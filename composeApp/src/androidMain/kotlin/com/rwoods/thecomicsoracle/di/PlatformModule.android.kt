package com.rwoods.thecomicsoracle.di

import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    // Empty on purpose: ComicsOracleApplication (androidApp) provides FirebaseAppCheckTokenProvider,
    // which keeps debugImplementation(firebase-appcheck-debug) scoped to debug APK builds.
}
