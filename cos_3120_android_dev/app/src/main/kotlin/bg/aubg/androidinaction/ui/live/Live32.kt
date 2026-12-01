package bg.aubg.androidinaction.ui.live

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import bg.aubg.androidinaction.data.sampleBreeds
import bg.aubg.androidinaction.ui.BreedListUiState
import bg.aubg.androidinaction.ui.toGroups
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// The code we write together in Class 3.2.

@Composable
fun LiveCounter(viewModel: CounterViewModel = viewModel()) {
    val taps by viewModel.taps.collectAsStateWithLifecycle()
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("$taps", fontSize = 64.sp)
        Button(onClick = { viewModel.tap() }) { Text("Tap") }
    }
}

class CounterViewModel : ViewModel() {
    private val _taps = MutableStateFlow(0)
    val taps: StateFlow<Int> = _taps.asStateFlow()

    fun tap() {
        _taps.update { it + 1 }
    }
}

@Preview(showBackground = true)
@Composable
fun LiveCounterPreview() {
    LiveCounter()
}

@Composable
fun LiveBreedList(uiState: BreedListUiState, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (uiState) {
            BreedListUiState.Loading -> CircularProgressIndicator()
            is BreedListUiState.Success -> Text("${uiState.groups.sumOf { it.breeds.size }} breeds")
            is BreedListUiState.Error -> Text("Couldn't load breeds: ${uiState.message}")
            BreedListUiState.Empty -> Text("No breeds to show")
        }
    }
}

@Preview(showBackground = true, heightDp = 160)
@Composable
fun LiveLoadingPreview() = LiveBreedList(BreedListUiState.Loading)

@Preview(showBackground = true, heightDp = 160)
@Composable
fun LiveSuccessPreview() = LiveBreedList(BreedListUiState.Success(sampleBreeds.take(3).toGroups()))

@Preview(showBackground = true, heightDp = 160)
@Composable
fun LiveErrorPreview() = LiveBreedList(BreedListUiState.Error("No connection"))

@Preview(showBackground = true, heightDp = 160)
@Composable
fun LiveEmptyPreview() = LiveBreedList(BreedListUiState.Empty)
