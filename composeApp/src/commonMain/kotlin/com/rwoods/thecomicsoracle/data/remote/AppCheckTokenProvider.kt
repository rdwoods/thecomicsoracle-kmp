package com.rwoods.thecomicsoracle.data.remote

interface AppCheckTokenProvider {
    suspend fun getToken(): String?
}

/**
 * Default no-op provider so the project compiles and runs before platform
 * Firebase App Check (Play Integrity on Android, App Attest on iOS) is wired up.
 */
class NoOpAppCheckTokenProvider : AppCheckTokenProvider {
    override suspend fun getToken(): String? = null
}
