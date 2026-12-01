package bg.aubg.androidinaction.domain

/**
 * A dog breed, as the app shows it.
 *
 * Same field names as in last week's exercises, plus `id` and `description`. This time
 * some of them can be null, because real data has gaps.
 */
data class Breed(
    val id: String,
    val name: String,
    val breedGroup: String?,
    val origin: String?,
    val lifeSpan: String?,
    val temperament: String,
    val description: String,
    val weight: String? = null,
    val history: String = "",
    val countryCode: String? = null,
    val height: String? = null,
    val imageUrl: String? = null,
)
