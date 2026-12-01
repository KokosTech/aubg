package bg.aubg.androidinaction.domain

import bg.aubg.androidinaction.data.BreedDto

/** The one place that knows both what the server sends and what our screens need. */
fun BreedDto.toDomain(): Breed = Breed(
    id = id,
    name = name,
    breedGroup = breedGroup,
    origin = origin,
    lifeSpan = lifeSpan,
    temperament = temperament ?: "",
    description = description ?: "",
    weight = weight?.metric,
    history = history ?: "",
    countryCode = countryCode,
    height = height?.metric,
    imageUrl = image?.url,
)
