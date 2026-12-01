package bg.aubg.androidinaction.exercises

/**
 * A dog breed, cut down to the five fields we need today.
 *
 * It's a `data class`, so `equals`, `toString` and `copy` come for free. That's also why the
 * tests can compare whole breeds with `assertEquals` and print readable failures.
 *
 * All the fields are non-null for now
 */
data class Breed(
    val name: String,
    val breedGroup: String,
    val origin: String,
    val lifeSpan: String,
    val temperament: String,
)

/**
 * Fourteen real breeds, copied from TheDogAPI
 */
val sampleBreeds: List<Breed> = listOf(
    Breed("Labrador Retriever", "Sporting", "Newfoundland, Canada", "10-12", "Friendly, outgoing, energetic, intelligent, gentle, eager to please"),
    Breed("German Shepherd", "Herding", "Germany", "9-13", "Confident, courageous, intelligent, loyal, protective"),
    Breed("Golden Retriever", "Sporting", "Scotland", "10-12", "Friendly, intelligent, devoted, confident, loyal, eager to please"),
    Breed("Beagle", "Hound", "England", "10-15", "Friendly, gentle, alert, outgoing, curious, energetic"),
    Breed("Poodle", "Non-Sporting", "Germany, France", "10-18", "Intelligent, athletic, alert, confident, loyal, eager to please"),
    Breed("Siberian Husky", "Working", "Siberia, Russia", "12-14", "Friendly, outgoing, intelligent, alert, gentle, independent, energetic"),
    Breed("Dachshund", "Hound", "Germany", "12-16", "Courageous, intelligent, independent, alert, playful, devoted"),
    Breed("Great Dane", "Working", "Germany", "7-10", "Friendly, gentle, confident, loyal, affectionate"),
    Breed("Border Collie", "Herding", "Anglo-Scottish border region", "12-15", "Intelligent, energetic, alert, work-focused, loyal, eager to please"),
    Breed("Rottweiler", "Working", "Rottweil, Germany", "9-10", "Confident, loyal, courageous, calm, protective, affectionate"),
    Breed("Bulldog", "Non-Sporting", "England", "8-10", "Friendly, courageous, calm, docile, loyal"),
    Breed("Shih Tzu", "Toy", "Tibet/China", "10-18", "Affectionate, playful, outgoing, loyal"),
    Breed("Boxer", "Working", "Germany", "10-12", "Playful, energetic, loyal, intelligent, friendly, alert"),
    Breed("Yorkshire Terrier", "Toy", "Yorkshire, England", "12-16", "Confident, courageous, energetic, affectionate, alert, intelligent"),
)

// ---------------------------------------------------------------------------
// Exercises
//
// Replace each TODO() with a real implementation and run the tests until they pass.
//
// Every answer is a single expression, so you can use the `=` form instead of a
// body in braces. If you start writing a loop, there's a collection
// function that already does it.
//
// You're graded on the attempt, not the result. Red tests still count, so submit
// whatever you have at the end of the lab.
// ---------------------------------------------------------------------------

/**
 * Exercise 1: `map`
 *
 * Return just the names, in their original order.
 *
 * Hint: `map` turns every element into something else. Inside the lambda the element
 * is called `it`, unless you give it a name.
 */
fun breedNames(breeds: List<Breed>): List<String> = breeds.map { it.name }

/**
 * Exercise 2: `filter`
 *
 * Return only the breeds in the given group (exact match).
 *
 * Hint: `filter` keeps the elements for which the lambda returns `true`.
 */
fun breedsInGroup(breeds: List<Breed>, group: String): List<Breed> =
    breeds.filter { it.breedGroup == group }

/**
 * Exercise 3: `sortedBy`
 *
 * Return the breeds sorted alphabetically by name.
 *
 * Hint: `sortedBy` takes a lambda that returns what to sort on. It gives you back a new
 * list and leaves the original alone.
 */
fun sortedByName(breeds: List<Breed>): List<Breed> = breeds.sortedBy { it.name }

/**
 * Exercise 4: `split`
 *
 * The API sends `temperament` as one string, separated by a comma and a space:
 *
 *     "Friendly, outgoing, energetic, intelligent, gentle, eager to please"
 *
 * Return it as a list of traits:
 *
 *     ["Friendly", "outgoing", "energetic", "intelligent", "gentle", "eager to please"]
 *
 * Hint: `split` takes the separator as a string. Don't forget the space.
 */
fun temperamentsOf(breed: Breed): List<String> = breed.temperament.split(", ")

/**
 * Exercise 5: `filter` again, using Exercise 4
 *
 * Return the breeds that have the given trait, ignoring case, so `"friendly"` also
 * finds `"Friendly"`.
 *
 * Hint: call your `temperamentsOf` from here. `any { ... }` checks whether at least one
 * element matches, and `equals(other, ignoreCase = true)` compares strings without case.
 */
fun breedsWithTrait(breeds: List<Breed>, trait: String): List<Breed> =
    breeds.filter { breed -> temperamentsOf(breed).any { it.equals(trait, ignoreCase = true) } }

/**
 * Exercise 6: string templates
 *
 * For the Labrador, return exactly:
 *
 *     "Labrador Retriever (Sporting) from Newfoundland, Canada, lives 10-12 years"
 *
 * Hint: `"$name"` inserts a variable, `"${breed.name}"` inserts an expression. You only
 * need the braces for the second one.
 */
fun describe(breed: Breed): String =
    "${breed.name} (${breed.breedGroup}) from ${breed.origin}, lives ${breed.lifeSpan} years"

/**
 * Exercise 7 (stretch): only if you've finished the rest
 *
 * Sort the breeds by how long they live, shortest first. Use the lower number of the
 * `lifeSpan` range, so `"7-10"` counts as 7.
 *
 * Hint: three calls chained together. Split on `"-"`, take the first part, turn it into
 * an `Int`.
 *
 * In Session 3 you'll see a parser that does the same thing to messier input, like
 * `"Male: 25-30; Female: 20-25"`.
 */
fun byShortestLifeSpan(breeds: List<Breed>): List<Breed> =
    breeds.sortedBy { it.lifeSpan.split("-").first().toInt() }
