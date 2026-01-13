package com.wfhtech.findshows.userInterface.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.wfhtech.findshows.userInterface.components.ItemCard
import com.wfhtech.findshows.userInterface.components.Shimmer
import com.wfhtech.findshows.utils.UiState




@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onItemClick: (Int) -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }

    when (state) {

        is UiState.Loading -> {
            Shimmer()
        }

        is UiState.Error -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text((state as UiState.Error).message)
                Button(onClick = { viewModel.retry() }) {
                    Text("Retry")
                }
            }
        }

        is UiState.Success -> {
            val (movies, shows) = (state as UiState.Success).data

            Column(modifier = Modifier.fillMaxSize()
                .padding(vertical = 25.dp)
                .statusBarsPadding()
                .navigationBarsPadding()) {
                TabRow(selectedTabIndex = selectedTab) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Movies") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("TV Shows") }
                    )
                }

                LazyColumn {
                    if (selectedTab == 0) {
                        items(movies) { movie ->
                            ItemCard(
                                item = movie,
                                onClick = { onItemClick(movie.id) }
                            )
                        }
                    } else {
                        items(shows) { show ->
                            ItemCard(
                                item = show,
                                onClick = { onItemClick(show.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

