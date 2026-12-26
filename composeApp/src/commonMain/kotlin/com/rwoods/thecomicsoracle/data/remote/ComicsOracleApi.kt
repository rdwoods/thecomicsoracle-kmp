package com.rwoods.thecomicsoracle.data.remote

import com.rwoods.thecomicsoracle.data.remote.response.ComicCharacterResponse
import com.rwoods.thecomicsoracle.data.remote.response.VideoResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter

class ComicsOracleApi(
    private val httpClient: HttpClient,
    private val appCheckTokenProvider: AppCheckTokenProvider
) {
    suspend fun getCharactersByName(
        filter: String,
        limit: Int = 20
    ): ComicCharacterResponse {
        val token = appCheckTokenProvider.getToken()
        return httpClient.get("${ApiConfig.PROXY_BASE_URL}characters") {
            parameter("filter", filter)
            parameter("limit", limit)
            if (!token.isNullOrBlank()) {
                header(ApiConfig.HEADER_APP_CHECK, token)
            }
        }.body()
    }

    suspend fun getVideosByName(
        filter: String,
        limit: Int = 20
    ): VideoResponse {
        val token = appCheckTokenProvider.getToken()
        return httpClient.get("${ApiConfig.PROXY_BASE_URL}videos/") {
            parameter("filter", filter)
            parameter("limit", limit)
            if (!token.isNullOrBlank()) {
                header(ApiConfig.HEADER_APP_CHECK, token)
            }
        }.body()
    }
}
