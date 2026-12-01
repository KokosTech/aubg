package bg.aubg.androidinaction.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bg.aubg.androidinaction.R
import bg.aubg.androidinaction.data.sampleBreeds
import bg.aubg.androidinaction.domain.Breed
import coil3.compose.AsyncImage

/**
 * The card from Class 2.1, now without state of its own. It's told whether it's [expanded]
 * and reports a tap through [onClick]. Whoever calls it decides what a tap does.
 */
@Composable
fun BreedCard(
    breed: Breed,
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(onClick = onClick, modifier = modifier.fillMaxWidth().animateContentSize()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.ic_pets),
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                )
                Text(
                    breed.name,
                    modifier = Modifier.padding(start = 12.dp),
                    fontWeight = FontWeight.Bold,
                )
            }
            Text(
                "${breed.breedGroup ?: "Unknown group"}, from ${breed.origin ?: "unknown origin"}" +
                    (breed.countryCode?.let { " ($it)" } ?: ""),
                fontSize = 12.sp,
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                temperamentsOf(breed).forEach { trait ->
                    SuggestionChip(onClick = {}, label = { Text(trait) })
                }
            }
            Text(breed.lifeSpan?.let { "Lives $it years" } ?: "Life span unknown")
            breed.weight?.let { Text("Weight (kg): $it") }
            breed.height?.let { Text("Height (cm): $it") }
            if (expanded) {
                breed.imageUrl?.let { url ->
                    AsyncImage(
                        model = url,
                        contentDescription = breed.name,
                        modifier = Modifier.padding(top = 8.dp).size(120.dp),
                    )
                }
                Text(breed.description, modifier = Modifier.padding(top = 8.dp))
                Text(breed.history, fontSize = 12.sp)
            }
        }
    }
}

private fun temperamentsOf(breed: Breed): List<String> = breed.temperament.split(", ")

@Preview(showBackground = true)
@Composable
fun BeaglePreview() {
    BreedCard(sampleBreeds.first { it.name == "Beagle" }, expanded = true, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun BasenjiPreview() {
    BreedCard(sampleBreeds.first { it.name == "Basenji" }, expanded = false, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun AffenpinscherPreview() {
    BreedCard(sampleBreeds.first { it.name == "Affenpinscher" }, expanded = false, onClick = {})
}
