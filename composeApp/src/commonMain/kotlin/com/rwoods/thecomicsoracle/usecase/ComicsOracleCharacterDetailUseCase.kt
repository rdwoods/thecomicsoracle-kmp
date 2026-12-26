package com.rwoods.thecomicsoracle.usecase

import com.rwoods.thecomicsoracle.data.model.ComicCharacter
import com.rwoods.thecomicsoracle.data.repository.ComicsOracleRepository
import kotlinx.coroutines.flow.Flow

class ComicsOracleCharacterDetailUseCase(
    private val repository: ComicsOracleRepository
) {
    operator fun invoke(selected: Boolean, character: ComicCharacter): Flow<Boolean> =
        repository.selectOrUnselectFavoriteCharacter(selected, character)
}
