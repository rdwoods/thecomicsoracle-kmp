package com.rwoods.thecomicsoracle.ui

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination {
    @Serializable
    data object Home : Destination

    @Serializable
    data class CharacterDetails(val characterJson: String) : Destination

    @Serializable
    data class Video(val videoJson: String) : Destination
}
