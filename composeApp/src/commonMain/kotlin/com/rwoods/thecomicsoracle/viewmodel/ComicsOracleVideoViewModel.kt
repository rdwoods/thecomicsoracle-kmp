package com.rwoods.thecomicsoracle.viewmodel

import com.rwoods.thecomicsoracle.ui.state.VideoEffect
import com.rwoods.thecomicsoracle.ui.state.VideoIntent
import com.rwoods.thecomicsoracle.ui.state.VideoState
import com.rwoods.thecomicsoracle.usecase.ComicsOracleVideoUseCase
import com.rwoods.thecomicsoracle.viewmodel.base.BaseViewModel

class ComicsOracleVideoViewModel(
    @Suppress("unused") private val videoUseCase: ComicsOracleVideoUseCase
) : BaseViewModel<VideoIntent, VideoState, VideoEffect>(initialState = VideoState()) {

    override suspend fun reduce(intent: VideoIntent) {
        when (intent) {
            is VideoIntent.Initialize -> {
                updateState {
                    copy(
                        isLoading = false,
                        highResVideoUrl = intent.highResUrl,
                        lowResVideoUrl = intent.lowResUrl,
                        currentVideoUrl = intent.highResUrl ?: intent.lowResUrl,
                        error = null
                    )
                }
            }

            VideoIntent.PlayHighRes -> {
                updateState { copy(currentVideoUrl = highResVideoUrl ?: currentVideoUrl) }
            }

            VideoIntent.PlayLowRes -> {
                updateState { copy(currentVideoUrl = lowResVideoUrl ?: currentVideoUrl) }
            }
        }
    }
}
