package com.rwoods.thecomicsoracle.data.remote.response

import com.rwoods.thecomicsoracle.data.model.ComicCharacter
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ComicCharacterResponse(
    @SerialName("results") val comicCharacters: List<ComicCharacter> = emptyList()
)
