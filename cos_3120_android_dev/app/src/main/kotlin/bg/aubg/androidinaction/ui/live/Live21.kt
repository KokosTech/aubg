package bg.aubg.androidinaction.ui.live

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import bg.aubg.androidinaction.R
import bg.aubg.androidinaction.data.sampleBreeds

// The code we write together in Class 2.1.

private val beagle = sampleBreeds.first { it.name == "Beagle" }

@Composable
fun LiveCard() {
    Column(modifier = Modifier.padding(16.dp)) {
        Row {
            Image(
                painter = painterResource(R.drawable.ic_pets),
                contentDescription = null,
            )
            // Padding first, then background, so the yellow is only behind the text
            Text(beagle.name, modifier = Modifier.padding(8.dp).background(Color.Yellow))
        }
        Text(beagle.temperament)
        Button(onClick = {}) {
            Text("More")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LiveCardPreview() {
    LiveCard()
}
