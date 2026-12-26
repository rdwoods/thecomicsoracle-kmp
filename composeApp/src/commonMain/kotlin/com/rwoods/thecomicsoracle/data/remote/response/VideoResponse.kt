package com.rwoods.thecomicsoracle.data.remote.response

import com.rwoods.thecomicsoracle.data.model.ComicVideo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoResponse(
    @SerialName("results") val comicVideos: List<ComicVideo> = emptyList()
)
