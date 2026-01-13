package com.wfhtech.findshows.userInterface.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.http.HttpException
import com.wfhtech.findshows.data.Repository
import com.wfhtech.findshows.data.model.Movie
import com.wfhtech.findshows.data.model.Show
import com.wfhtech.findshows.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: Repository
): ViewModel() {

    private val _uiState =
        MutableStateFlow<UiState<Pair<List<Movie>, List<Show>>>>(UiState.Loading)
    val uiState: StateFlow<UiState<Pair<List<Movie>, List<Show>>>> = _uiState

    init {
        fetchData()
    }
    private fun fetchData() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val result = withContext(Dispatchers.IO) {
                    val movies = repository.getMovies()
                    val shows = repository.getTvShows()
                    movies to shows
                }

                _uiState.value = UiState.Success(result)

            } catch (e: UnknownHostException) {
                _uiState.value = UiState.Error("No internet connection")

            } catch (e: HttpException) {
                _uiState.value = UiState.Error(e.message ?: "Server error")

            } catch (e: Exception) {
                _uiState.value = UiState.Error("Something went wrong")
            }
        }
    }

    fun retry() = fetchData()

}