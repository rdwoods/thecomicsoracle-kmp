package com.rwoods.thecomicsoracle.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ComicCharacter(
    val id: Int = 0,
    val name: String? = null,
    val gender: String? = null,
    @SerialName("image") val image: Image? = null,
    val deck: String? = null,
    val description: String? = null
)
