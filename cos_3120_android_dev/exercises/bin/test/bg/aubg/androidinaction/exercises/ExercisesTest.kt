package bg.aubg.androidinaction.exercises

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Tests for Class 1.2. Don't edit this file. Edit `Exercises.kt` and run these until they pass.
 *
 * To run them, right-click this file in Android Studio and choose "Run 'ExercisesTest'",
 * or from a terminal in the project folder:
 *
 *     ./gradlew :exercises:test
 *
 * The expected values all come from real TheDogAPI data.
 */
class ExercisesTest {

    // Exercise 1: map

    @Test
    fun `exercise 1 - breedNames returns every name in the original order`() {
        assertEquals(
            listOf(
                "Labrador Retriever", "German Shepherd", "Golden Retriever", "Beagle",
                "Poodle", "Siberian Husky", "Dachshund", "Great Dane", "Border Collie",
                "Rottweiler", "Bulldog", "Shih Tzu", "Boxer", "Yorkshire Terrier",
            ),
            breedNames(sampleBreeds),
        )
    }

    @Test
    fun `exercise 1 - breedNames of an empty list is an empty list`() {
        assertEquals(emptyList<String>(), breedNames(emptyList()))
    }

    // Exercise 2: filter

    @Test
    fun `exercise 2 - breedsInGroup finds the working dogs`() {
        assertEquals(
            listOf("Siberian Husky", "Great Dane", "Rottweiler", "Boxer"),
            breedsInGroup(sampleBreeds, "Working").map { it.name },
        )
    }

    @Test
    fun `exercise 2 - breedsInGroup finds the toy dogs`() {
        assertEquals(
            listOf("Shih Tzu", "Yorkshire Terrier"),
            breedsInGroup(sampleBreeds, "Toy").map { it.name },
        )
    }

    @Test
    fun `exercise 2 - breedsInGroup returns nothing for a group we do not have`() {
        assertEquals(emptyList<Breed>(), breedsInGroup(sampleBreeds, "Terrier"))
    }

    // Exercise 3: sortedBy

    @Test
    fun `exercise 3 - sortedByName orders alphabetically`() {
        assertEquals(
            listOf(
                "Beagle", "Border Collie", "Boxer", "Bulldog", "Dachshund",
                "German Shepherd", "Golden Retriever", "Great Dane", "Labrador Retriever",
                "Poodle", "Rottweiler", "Shih Tzu", "Siberian Husky", "Yorkshire Terrier",
            ),
            sortedByName(sampleBreeds).map { it.name },
        )
    }

    @Test
    fun `exercise 3 - sortedByName leaves the original list alone`() {
        val before = sampleBreeds.map { it.name }
        sortedByName(sampleBreeds)
        assertEquals(before, sampleBreeds.map { it.name })
    }

    // Exercise 4: split

    @Test
    fun `exercise 4 - temperamentsOf splits on comma and space`() {
        val labrador = sampleBreeds.first { it.name == "Labrador Retriever" }
        assertEquals(
            listOf("Friendly", "outgoing", "energetic", "intelligent", "gentle", "eager to please"),
            temperamentsOf(labrador),
        )
    }

    @Test
    fun `exercise 4 - temperamentsOf keeps multi-word traits in one piece`() {
        val collie = sampleBreeds.first { it.name == "Border Collie" }
        assertEquals("work-focused", temperamentsOf(collie)[3])
        assertEquals("eager to please", temperamentsOf(collie).last())
    }

    // Exercise 5: filter, using Exercise 4

    @Test
    fun `exercise 5 - breedsWithTrait finds the friendly ones regardless of case`() {
        // Boxer is only here because the comparison ignores case. Its temperament
        // says "friendly", all the others say "Friendly".
        assertEquals(
            listOf(
                "Labrador Retriever", "Golden Retriever", "Beagle", "Siberian Husky",
                "Great Dane", "Bulldog", "Boxer",
            ),
            breedsWithTrait(sampleBreeds, "friendly").map { it.name },
        )
    }

    @Test
    fun `exercise 5 - breedsWithTrait matches whole traits, not fragments`() {
        // "aler" is part of "alert" but isn't a trait, so nothing should match.
        assertEquals(emptyList<Breed>(), breedsWithTrait(sampleBreeds, "aler"))
    }

    @Test
    fun `exercise 5 - breedsWithTrait finds the loyal ones`() {
        assertEquals(
            listOf(
                "German Shepherd", "Golden Retriever", "Poodle", "Great Dane",
                "Border Collie", "Rottweiler", "Bulldog", "Shih Tzu", "Boxer",
            ),
            breedsWithTrait(sampleBreeds, "Loyal").map { it.name },
        )
    }

    // Exercise 6: string templates

    @Test
    fun `exercise 6 - describe builds the sentence exactly`() {
        val labrador = sampleBreeds.first { it.name == "Labrador Retriever" }
        assertEquals(
            "Labrador Retriever (Sporting) from Newfoundland, Canada, lives 10-12 years",
            describe(labrador),
        )
    }

    @Test
    fun `exercise 6 - describe works for a different breed too`() {
        val pug = Breed("Pug", "Toy", "China", "12-15", "Affectionate, playful")
        assertEquals("Pug (Toy) from China, lives 12-15 years", describe(pug))
    }

    // Exercise 7: stretch

    @Test
    fun `exercise 7 - byShortestLifeSpan sorts on the lower number of the range`() {
        assertEquals(
            listOf(
                "Great Dane", "Bulldog", "German Shepherd", "Rottweiler",
                "Labrador Retriever", "Golden Retriever", "Beagle", "Poodle",
                "Shih Tzu", "Boxer", "Siberian Husky", "Dachshund",
                "Border Collie", "Yorkshire Terrier",
            ),
            byShortestLifeSpan(sampleBreeds).map { it.name },
        )
    }

    @Test
    fun `exercise 7 - byShortestLifeSpan sorts numerically, not alphabetically`() {
        // As strings, "10-12" sorts before "9-13". As numbers it doesn't.
        val two = listOf(
            Breed("Ten", "Toy", "Nowhere", "10-12", "Calm"),
            Breed("Nine", "Toy", "Nowhere", "9-13", "Calm"),
        )
        assertEquals(listOf("Nine", "Ten"), byShortestLifeSpan(two).map { it.name })
    }
}
