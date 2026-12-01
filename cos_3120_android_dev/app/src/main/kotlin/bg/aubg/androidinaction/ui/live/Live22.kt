package bg.aubg.androidinaction.ui.live

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import bg.aubg.androidinaction.data.sampleBreeds

// The code we write together in Class 2.2.

private val beagle = sampleBreeds.first { it.name == "Beagle" }

@Composable
fun LiveExpand() {
    // Step 1 was `var expanded = false`: clicking changed it, and nothing happened.
    // Step 2 was `by mutableStateOf(false)`: every re-run made a new one, set to false.
    var expanded by remember { mutableStateOf(false) }
    Column {
        Text(beagle.name)
        if (expanded) {
            Text(beagle.description)
        }
        Button(onClick = { expanded = !expanded }) {
            // Step 4: the label follows the state
            Text(if (expanded) "Less" else "More")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LiveExpandPreview() {
    LiveExpand()
}
