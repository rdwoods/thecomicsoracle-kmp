package com.rwoods.thecomicsoracle.data.repository

import com.rwoods.thecomicsoracle.data.model.ComicCharacter
import com.rwoods.thecomicsoracle.data.model.ComicVideo
import kotlinx.coroutines.flow.Flow

interface ComicsOracleRepository {
    fun getCharactersFromRest(searchText: String): Flow<List<ComicCharacter>>
    fun getVideosFromRest(searchText: String): Flow<List<ComicVideo>>
    fun getFavoritesFromDatabase(): Flow<List<ComicCharacter>>
    fun selectOrUnselectFavoriteCharacter(selected: Boolean, character: ComicCharacter): Flow<Boolean>
}
