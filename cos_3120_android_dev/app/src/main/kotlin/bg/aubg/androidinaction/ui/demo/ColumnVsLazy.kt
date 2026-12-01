package bg.aubg.androidinaction.ui.demo

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import bg.aubg.androidinaction.data.sampleBreeds
import bg.aubg.androidinaction.domain.Breed
import bg.aubg.androidinaction.ui.BreedCard

// The Class 2.2 demo: the same 100 cards in a Column and in a LazyColumn.
// Open Logcat, filter on "Composed", and count the lines each one writes.

@Composable
fun ColumnVsLazy(modifier: Modifier = Modifier) {
    var lazy by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp),
        ) {
            Text("LazyColumn", modifier = Modifier.weight(1f))
            Switch(checked = lazy, onCheckedChange = { lazy = it })
        }

        if (lazy) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                items(sampleBreeds) { breed -> LoggedCard(breed) }
            }
        } else {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                sampleBreeds.forEach { breed -> LoggedCard(breed) }
            }
        }
    }
}

// Writes one Logcat line each time the card is composed. SideEffect is only here to make
// that visible. Don't copy it into real code.
@Composable
private fun LoggedCard(breed: Breed) {
    SideEffect { Log.d("Composed", breed.name) }
    BreedCard(breed = breed, expanded = false, onClick = {})
}

@Preview(showBackground = true)
@Composable
fun ColumnVsLazyPreview() {
    ColumnVsLazy()
}
