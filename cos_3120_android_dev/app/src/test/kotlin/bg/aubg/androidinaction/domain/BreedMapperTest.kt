package bg.aubg.androidinaction.domain

import bg.aubg.androidinaction.data.BreedDto
import bg.aubg.androidinaction.data.dogJson
import org.junit.Assert.assertEquals
import org.junit.Test

class BreedMapperTest {

    private val affenpinscher = """
        {
          "id": "1",
          "name": "Affenpinscher",
          "breed_group": "Toy",
          "life_span": "12-15",
          "temperament": "Confident, alert, playful, loyal, courageous",
          "origin": "Germany",
          "history": "Originating in 17th-century Germany, bred down from larger terriers to be skilled ratters in homes, kitchens and stables.",
          "weight": { "imperial": "7-10", "metric": "3.2-4.5" }
        }
    """.trimIndent()

    private fun breed() = dogJson.decodeFromString<BreedDto>(affenpinscher).toDomain()

    @Test
    fun nameIsMapped() = assertEquals("Affenpinscher", breed().name)

    @Test
    fun missingDescriptionBecomesEmpty() = assertEquals("", breed().description)

    @Test
    fun historyIsMapped() = assertEquals(
        "Originating in 17th-century Germany, bred down from larger terriers to be skilled ratters in homes, kitchens and stables.",
        breed().history,
    )
}
