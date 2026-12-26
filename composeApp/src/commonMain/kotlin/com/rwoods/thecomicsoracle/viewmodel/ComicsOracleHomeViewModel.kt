package com.rwoods.thecomicsoracle.viewmodel

import com.rwoods.thecomicsoracle.ui.state.HomeEffect
import com.rwoods.thecomicsoracle.ui.state.HomeIntent
import com.rwoods.thecomicsoracle.ui.state.HomeState
import com.rwoods.thecomicsoracle.usecase.ComicsOracleHomeCharacterUseCase
import com.rwoods.thecomicsoracle.usecase.ComicsOracleVideoUseCase
import com.rwoods.thecomicsoracle.viewmodel.base.BaseViewModel
import kotlinx.coroutines.flow.collectLatest

class ComicsOracleHomeViewModel(
    private val characterUseCase: ComicsOracleHomeCharacterUseCase,
    private val videoUseCase: ComicsOracleVideoUseCase
) : BaseViewModel<HomeIntent, HomeState, HomeEffect>(initialState = HomeState()) {

    override suspend fun reduce(intent: HomeIntent) {
        updateState { copy(isLoading = true, error = null) }

        when (intent) {
            is HomeIntent.SearchCharacter -> {
                launchCoroutine(getExceptionHandler { e -> handleError(e) }) {
                    characterUseCase(intent.searchText).collectLatest { characters ->
                        updateState {
                            copy(
                                isLoading = false,
                                characters = characters,
                                comicVideos = emptyList(),
                                searchType = HomeState.SearchType.CHARACTER
                            )
                        }
                    }
                }
            }

            is HomeIntent.SearchVideo -> {
                launchCoroutine(getExceptionHandler { e -> handleError(e) }) {
                    videoUseCase(intent.searchText).collectLatest { videos ->
                        updateState {
                            copy(
                                isLoading = false,
                                characters = emptyList(),
                                comicVideos = videos,
                                searchType = HomeState.SearchType.VIDEO
                            )
                        }
                    }
                }
            }
        }
    }

    private fun handleError(throwable: Throwable) {
        updateState { copy(isLoading = false, error = throwable.message ?: "Something went wrong") }
    }
}
