package com.rwoods.thecomicsoracle.data.repository

import com.rwoods.thecomicsoracle.data.model.ComicCharacter
import com.rwoods.thecomicsoracle.data.model.ComicVideo
import com.rwoods.thecomicsoracle.data.remote.ComicsOracleApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update

class ComicsOracleRepositoryImpl(
    private val api: ComicsOracleApi
) : ComicsOracleRepository {

    // In-memory favorites placeholder until SQLDelight/Room KMP persistence is added.
    private val favorites = MutableStateFlow<List<ComicCharacter>>(emptyList())

    override fun getCharactersFromRest(searchText: String): Flow<List<ComicCharacter>> = flow {
        val response = api.getCharactersByName(filter = "name:$searchText", limit = 20)
        emit(response.comicCharacters)
    }

    override fun getVideosFromRest(searchText: String): Flow<List<ComicVideo>> = flow {
        val response = api.getVideosByName(filter = "name:$searchText", limit = 20)
        emit(response.comicVideos)
    }

    override fun getFavoritesFromDatabase(): Flow<List<ComicCharacter>> = favorites

    override fun selectOrUnselectFavoriteCharacter(
        selected: Boolean,
        character: ComicCharacter
    ): Flow<Boolean> = flow {
        favorites.update { current ->
            if (selected) {
                current.filterNot { it.id == character.id } + character
            } else {
                current.filterNot { it.id == character.id }
            }
        }
        emit(selected)
    }
}
