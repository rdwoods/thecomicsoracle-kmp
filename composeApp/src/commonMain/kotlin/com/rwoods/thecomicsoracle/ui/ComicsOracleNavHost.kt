package com.rwoods.thecomicsoracle.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.rwoods.thecomicsoracle.data.model.ComicCharacter
import com.rwoods.thecomicsoracle.data.model.ComicVideo
import com.rwoods.thecomicsoracle.ui.state.CharacterDetailsIntent
import com.rwoods.thecomicsoracle.viewmodel.ComicsOracleCharacterDetailViewModel
import com.rwoods.thecomicsoracle.viewmodel.ComicsOracleHomeViewModel
import com.rwoods.thecomicsoracle.viewmodel.ComicsOracleVideoViewModel
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.koin.compose.viewmodel.koinViewModel

private val navJson = Json { ignoreUnknownKeys = true }

@Composable
fun ComicsOracleNavHost(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Destination.Home,
        modifier = modifier
    ) {
        composable<Destination.Home> {
            val viewModel: ComicsOracleHomeViewModel = koinViewModel()
            ComicsOracleHomeScreen(
                viewModel = viewModel,
                onCharacterClick = { character ->
                    navController.navigate(
                        Destination.CharacterDetails(navJson.encodeToString(character))
                    )
                },
                onVideoClick = { video ->
                    navController.navigate(
                        Destination.Video(navJson.encodeToString(video))
                    )
                }
            )
        }

        composable<Destination.CharacterDetails> { backStackEntry ->
            val route = backStackEntry.toRoute<Destination.CharacterDetails>()
            val character = runCatching {
                navJson.decodeFromString<ComicCharacter>(route.characterJson)
            }.getOrNull()
            val viewModel: ComicsOracleCharacterDetailViewModel = koinViewModel()

            ComicsOracleCharacterDetailScreen(
                viewModel = viewModel,
                character = character,
                onBackClick = { navController.popBackStack() },
                onFavoriteSelected = { selected, selectedCharacter ->
                    viewModel.onIntent(
                        CharacterDetailsIntent.SelectOrUnselectFavorite(selected, selectedCharacter)
                    )
                }
            )
        }

        composable<Destination.Video> { backStackEntry ->
            val route = backStackEntry.toRoute<Destination.Video>()
            val comicVideo = runCatching {
                navJson.decodeFromString<ComicVideo>(route.videoJson)
            }.getOrNull()
            val viewModel: ComicsOracleVideoViewModel = koinViewModel()

            ComicsOracleVideoScreen(
                viewModel = viewModel,
                comicVideo = comicVideo,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
