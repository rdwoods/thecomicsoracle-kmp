package com.rwoods.thecomicsoracle.ui.state

data class VideoState(
    val isLoading: Boolean = false,
    val highResVideoUrl: String? = null,
    val lowResVideoUrl: String? = null,
    val currentVideoUrl: String? = null,
    val error: String? = null
)

sealed interface VideoIntent {
    data class Initialize(val highResUrl: String?, val lowResUrl: String?) : VideoIntent
    data object PlayHighRes : VideoIntent
    data object PlayLowRes : VideoIntent
}

sealed interface VideoEffect
