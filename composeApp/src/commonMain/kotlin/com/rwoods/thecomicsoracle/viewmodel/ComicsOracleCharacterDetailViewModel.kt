package com.rwoods.thecomicsoracle.viewmodel

import com.rwoods.thecomicsoracle.ui.state.CharacterDetailsEffect
import com.rwoods.thecomicsoracle.ui.state.CharacterDetailsIntent
import com.rwoods.thecomicsoracle.ui.state.CharacterDetailsState
import com.rwoods.thecomicsoracle.usecase.ComicsOracleCharacterDetailUseCase
import com.rwoods.thecomicsoracle.viewmodel.base.BaseViewModel
import kotlinx.coroutines.flow.collectLatest

class ComicsOracleCharacterDetailViewModel(
    private val characterDetailUseCase: ComicsOracleCharacterDetailUseCase
) : BaseViewModel<CharacterDetailsIntent, CharacterDetailsState, CharacterDetailsEffect>(
    initialState = CharacterDetailsState()
) {
    override suspend fun reduce(intent: CharacterDetailsIntent) {
        when (intent) {
            is CharacterDetailsIntent.SelectOrUnselectFavorite -> {
                launchCoroutine(getExceptionHandler { e -> handleError(e) }) {
                    characterDetailUseCase(intent.selected, intent.character).collectLatest { result ->
                        updateState { copy(isLoading = false, selected = result, error = null) }
                    }
                }
            }
        }
    }

    private fun handleError(throwable: Throwable) {
        updateState { copy(isLoading = false, error = throwable.message ?: "Something went wrong") }
    }
}
