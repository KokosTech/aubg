package bg.aubg.androidinaction.ui

import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import bg.aubg.androidinaction.data.sampleBreeds
import bg.aubg.androidinaction.hal.ShakeDetector

@Composable
fun BreedListScreen(
    onAboutClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: BreedListViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val shakeDetector = remember(context, viewModel) {
        ShakeDetector(context, {
            // https://developer.android.com/develop/ui/views/haptics/haptic-feedback
            val vibrator = context.getSystemService(Vibrator::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                vibrator.vibrate(VibrationEffect.createPredefined(VibrationEffect.EFFECT_HEAVY_CLICK))
            }
            // pick random breed
            viewModel.pickRandomBreed()
        })
    }

    // lifecycle
    val canShake = uiState is BreedListUiState.Success
    LifecycleResumeEffect(shakeDetector, canShake) {
        if (canShake) shakeDetector.start()
        onPauseOrDispose {
            shakeDetector.stop()
//            Log.i("LIFECYCLE", "bye")
        }
    }

    // random breed chooser
    val randomBreed = (uiState as? BreedListUiState.Success)?.randomBreed
    randomBreed?.let {
        DogDialog(it, onDismissRequest = { viewModel.dismissRandomBreed() })
    }

    Column(modifier) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            IconButton(onClick = onAboutClick) {
                Icon(Icons.Default.Info, contentDescription = "About")
            }
        }
        BreedListContent(
            uiState = uiState,
            onRetry = { viewModel.load() },
            modifier = Modifier.weight(1f),
            onBreedClick = { viewModel.onBreedClick(it) },
        )
    }
}

@Composable
fun BreedListContent(
    uiState: BreedListUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    onBreedClick: (String) -> Unit = {},
) {
    // Step 2: one branch per state, and the compiler checks we've got them all
    when (uiState) {
        BreedListUiState.Loading -> Centered(modifier) { CircularProgressIndicator() }
        is BreedListUiState.Success -> BreedList(
            groups = uiState.groups,
            expandedId = uiState.expandedId,
            onBreedClick = onBreedClick,
            modifier = modifier,
        )

        is BreedListUiState.Error -> Centered(modifier) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(uiState.message)
                // Step 4: the button only reports the tap
                Button(onClick = onRetry) { Text("Retry") }
            }
        }

        BreedListUiState.Empty -> Centered(modifier) { Text("No breeds to show") }
    }
}

@Composable
private fun Centered(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) { content() }
}

@Composable
fun BreedList(
    groups: List<BreedGroup>,
    expandedId: String?,
    onBreedClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    // The ViewModel hands us the groups ready-made. This composable only draws them
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        groups.forEach { group ->
            stickyHeader(key = "group ${group.name}") {
                GroupHeader(group.name)
            }
            items(group.breeds, key = { it.id }) { breed ->
                BreedCard(
                    breed = breed,
                    expanded = breed.id == expandedId,
                    onClick = { onBreedClick(breed.id) },
                )
            }
        }
    }
}

@Composable
private fun GroupHeader(group: String) {
    Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxWidth()) {
        Text(
            group,
            modifier = Modifier.padding(vertical = 8.dp),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
        )
    }
}

// Step 3: four previews, four different screens
@Preview(showBackground = true, heightDp = 200)
@Composable
fun LoadingPreview() {
    BreedListContent(uiState = BreedListUiState.Loading, onRetry = {})
}

@Preview(showBackground = true, heightDp = 200)
@Composable
fun SuccessPreview() {
    BreedListContent(
        uiState = BreedListUiState.Success(sampleBreeds.take(3).toGroups()),
        onRetry = {})
}

@Preview(showBackground = true, heightDp = 200)
@Composable
fun ErrorPreview() {
    BreedListContent(uiState = BreedListUiState.Error("No connection"), onRetry = {})
}

@Preview(showBackground = true, heightDp = 200)
@Composable
fun EmptyPreview() {
    BreedListContent(uiState = BreedListUiState.Empty, onRetry = {})
}
