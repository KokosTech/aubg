package bg.aubg.androidinaction.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import bg.aubg.androidinaction.data.sampleBreeds
import bg.aubg.androidinaction.domain.Breed

@Composable
fun DogDialog(
    selectedBreed: Breed, onDismissRequest: () -> Unit, modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    Dialog(onDismissRequest = { onDismissRequest() }) {
        Card(modifier= Modifier.verticalScroll(scrollState)) {
            Column() {
                BreedCard(selectedBreed, false, { }, modifier)
                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(0.dp, 0.dp, 12.dp, 12.dp)
                ) {
                    Button(onClick = { onDismissRequest() }) {
                        Text("Dismiss")
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun SampleDialog() {
    DogDialog(sampleBreeds.first { it.name == "Beagle" }, { })
}