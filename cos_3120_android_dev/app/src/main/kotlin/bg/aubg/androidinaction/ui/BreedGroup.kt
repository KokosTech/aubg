package bg.aubg.androidinaction.ui

import bg.aubg.androidinaction.domain.Breed

/** One header in the list, and the breeds under it. */
data class BreedGroup(val name: String, val breeds: List<Breed>)

/** Sorts breeds into their groups, groups A to Z. Inside a group, breeds keep the order they came in. */
fun List<Breed>.toGroups(): List<BreedGroup> =
    groupBy { it.breedGroup ?: "Unknown group" }
        .toSortedMap()
        .map { (name, breeds) -> BreedGroup(name, breeds) }
