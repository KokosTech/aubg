package bg.aubg.androidinaction.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/**
 * One breed, shaped exactly like the JSON the server sends. Everything but the id and the
 * name can be missing, so it all defaults to null instead of crashing.
 */
@Serializable
data class BreedDto(
    val id: String,
    val name: String,
    val temperament: String? = null,
    val origin: String? = null,
    val description: String? = null,
    @SerialName("breed_group") val breedGroup: String? = null,
    @SerialName("life_span") val lifeSpan: String? = null,
    val weight: MeasureDto? = null,
    val history: String? = null,
    @SerialName("country_code") val countryCode: String? = null,
    val height: MeasureDto? = null,
    val image: ImageDto? = null,
)

/** The server sends weight as an object inside the breed, so it's a class here too. */
@Serializable
data class MeasureDto(val metric: String? = null, val imperial: String? = null)

@Serializable
data class ImageDto(val url: String? = null)

/** Skips any JSON key we don't have a property for. Without this, the first one crashes the app. */
val dogJson = Json { ignoreUnknownKeys = true }
