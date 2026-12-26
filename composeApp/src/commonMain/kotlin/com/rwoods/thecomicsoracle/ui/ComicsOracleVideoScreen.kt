package com.rwoods.thecomicsoracle.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rwoods.thecomicsoracle.data.model.ComicVideo
import com.rwoods.thecomicsoracle.ui.state.VideoIntent
import com.rwoods.thecomicsoracle.viewmodel.ComicsOracleVideoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComicsOracleVideoScreen(
    viewModel: ComicsOracleVideoViewModel,
    comicVideo: ComicVideo?,
    onBackClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(comicVideo) {
        viewModel.onIntent(
            VideoIntent.Initialize(
                highResUrl = comicVideo?.highUrl,
                lowResUrl = comicVideo?.lowUrl
            )
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("The Comics Oracle") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        val currentUrl = state.currentVideoUrl
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            currentUrl.isNullOrBlank() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "No video URL available")
                }
            }

            else -> {
                Column(modifier = Modifier.padding(padding)) {
                    Text(
                        text = comicVideo?.name.orEmpty(),
                        modifier = Modifier.padding(16.dp)
                    )

                    VideoPlayer(videoUrl = currentUrl)

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Button(
                            onClick = { viewModel.onIntent(VideoIntent.PlayHighRes) },
                            enabled = !state.highResVideoUrl.isNullOrBlank()
                        ) {
                            Text(text = "Play High Res")
                        }

                        Button(
                            onClick = { viewModel.onIntent(VideoIntent.PlayLowRes) },
                            enabled = !state.lowResVideoUrl.isNullOrBlank()
                        ) {
                            Text(text = "Play Low Res")
                        }
                    }
                }
            }
        }
    }
}
