package bg.aubg.androidinaction.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import bg.aubg.androidinaction.DogApp
import java.io.IOException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BreedListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = getApplication<DogApp>().repository

    private val _uiState = MutableStateFlow<BreedListUiState>(BreedListUiState.Loading)
    val uiState: StateFlow<BreedListUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        _uiState.value = BreedListUiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                val breeds = repository.getBreeds()
                if (breeds.isEmpty()) BreedListUiState.Empty else BreedListUiState.Success(breeds.toGroups())
            } catch (e: IOException) {
                Log.d("Network", "No connection")
                BreedListUiState.Error("No connection")
            }
        }
    }

    // Step 8: tapping the open card closes it. Only Success has cards to open
    fun onBreedClick(id: String) {
        _uiState.update { state ->
            if (state is BreedListUiState.Success) {
                state.copy(expandedId = if (state.expandedId == id) null else id)
            } else {
                state
            }
        }
    }

    fun pickRandomBreed() {
        _uiState.update { state ->
            if (state is BreedListUiState.Success && state.randomBreed == null) {
                val breed = state.groups
                    .flatMap { it.breeds }
                    .randomOrNull()

                state.copy(randomBreed = breed)
            } else {
                state
            }
        }
    }

    fun dismissRandomBreed() {
        _uiState.update { state ->
            if (state is BreedListUiState.Success) {
                state.copy(randomBreed = null)
            } else {
                state
            }
        }
    }
}
