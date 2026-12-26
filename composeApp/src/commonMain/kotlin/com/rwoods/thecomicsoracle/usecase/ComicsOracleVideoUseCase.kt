package com.rwoods.thecomicsoracle.usecase

import com.rwoods.thecomicsoracle.data.model.ComicVideo
import com.rwoods.thecomicsoracle.data.repository.ComicsOracleRepository
import kotlinx.coroutines.flow.Flow

class ComicsOracleVideoUseCase(
    private val repository: ComicsOracleRepository
) {
    operator fun invoke(searchText: String): Flow<List<ComicVideo>> =
        repository.getVideosFromRest(searchText)
}
