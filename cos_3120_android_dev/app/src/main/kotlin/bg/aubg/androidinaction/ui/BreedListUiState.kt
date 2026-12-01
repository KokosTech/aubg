package bg.aubg.androidinaction.ui

import bg.aubg.androidinaction.domain.Breed

/** Everything the breed list can be showing. Always exactly one of these. */
sealed interface BreedListUiState {
    data object Loading : BreedListUiState

    // Step 8: the open card only means something when there are breeds, so it lives here
    data class Success(
        val groups: List<BreedGroup>,
        val expandedId: String? = null,
        val randomBreed: Breed? = null
    ) : BreedListUiState

    data class Error(val message: String) : BreedListUiState
    data object Empty : BreedListUiState
}
