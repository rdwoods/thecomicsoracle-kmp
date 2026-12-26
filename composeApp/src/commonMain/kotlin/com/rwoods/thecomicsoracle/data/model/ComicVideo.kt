package com.rwoods.thecomicsoracle.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ComicVideo(
    val id: Long = 0,
    val name: String? = null,
    @SerialName("image") val image: Image? = null,
    @SerialName("high_url") val highUrl: String? = null,
    @SerialName("low_url") val lowUrl: String? = null
)
