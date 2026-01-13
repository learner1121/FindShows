package com.wfhtech.findshows.userInterface.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wfhtech.findshows.data.Repository
import com.wfhtech.findshows.data.model.DetailItem
import com.wfhtech.findshows.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.net.UnknownHostException

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: Repository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<UiState<DetailItem>>(UiState.Loading)
    val uiState: StateFlow<UiState<DetailItem>> = _uiState

    private val id: Int = savedStateHandle["id"] ?: -1

    init {
        if (id != -1) {
            fetchDetails()
        } else {
            _uiState.value = UiState.Error("Invalid item id")
        }
    }

    private fun fetchDetails() {
        viewModelScope.launch {
            try {
                val item = repository.getDetail(id)
                _uiState.value = UiState.Success(item)
            } catch (e: HttpException) {
                _uiState.value = UiState.Error("Server error: ${e.code()}")
            } catch (e: UnknownHostException) {
                _uiState.value = UiState.Error("No internet connection")
            } catch (e: Exception) {
                _uiState.value = UiState.Error("Something went wrong")
            }
        }
    }
    fun dRetry() = fetchDetails()
}
