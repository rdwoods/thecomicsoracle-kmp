package com.rwoods.thecomicsoracle.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

private val SENSITIVE_QUERY_PARAM_REGEX =
    Regex("([?&](?:api_key|key|token)=)([^&\\s]+)", RegexOption.IGNORE_CASE)

expect fun createPlatformHttpClient(config: HttpClientConfig<*>.() -> Unit): HttpClient

fun createComicsOracleHttpClient(enableLogging: Boolean = false): HttpClient {
    return createPlatformHttpClient {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                    explicitNulls = false
                }
            )
        }

        install(HttpTimeout) {
            requestTimeoutMillis = ApiConfig.TIMEOUT_MILLIS
            connectTimeoutMillis = ApiConfig.TIMEOUT_MILLIS
            socketTimeoutMillis = ApiConfig.TIMEOUT_MILLIS
        }

        install(DefaultRequest) {
            header(HttpHeaders.Accept, "application/json")
        }

        install(Logging) {
            level = if (enableLogging) LogLevel.HEADERS else LogLevel.NONE
            sanitizeHeader { header ->
                header.equals(ApiConfig.HEADER_APP_CHECK, ignoreCase = true) ||
                    header.equals(HttpHeaders.Authorization, ignoreCase = true)
            }
            logger = object : Logger {
                override fun log(message: String) {
                    val redacted = SENSITIVE_QUERY_PARAM_REGEX.replace(message, "$1REDACTED")
                    Logger.SIMPLE.log(redacted)
                }
            }
        }
    }
}
