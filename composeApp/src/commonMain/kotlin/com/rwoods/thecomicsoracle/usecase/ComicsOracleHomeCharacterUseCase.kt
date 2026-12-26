package com.rwoods.thecomicsoracle.usecase

import com.rwoods.thecomicsoracle.data.model.ComicCharacter
import com.rwoods.thecomicsoracle.data.repository.ComicsOracleRepository
import kotlinx.coroutines.flow.Flow

class ComicsOracleHomeCharacterUseCase(
    private val repository: ComicsOracleRepository
) {
    operator fun invoke(searchText: String): Flow<List<ComicCharacter>> =
        repository.getCharactersFromRest(searchText)
}
