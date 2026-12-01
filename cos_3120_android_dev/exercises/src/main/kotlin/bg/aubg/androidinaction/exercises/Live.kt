package bg.aubg.androidinaction.exercises

/**
 * What we type together in Class 1.2. You don't need it for the lab, but you can run it
 * with the green arrow next to `main`.
 */
fun main() {
    nullSafety()
    trailingLambdas()
}

private fun nullSafety() {
    println("--- null safety ---")
    val breed: String = "Bulgarian Shepherd"
    println(breed.length)

    val missing: String? = null
    println(missing?.length)
    println(missing?.length ?: 0)
    println(missing?.length ?: "no idea")
}

private fun trailingLambdas() {
    println("--- trailing lambdas ---")
    val breeds = sampleBreeds.take(3)

    val a = breeds.map({ breed -> breed.name })
    val b = breeds.map() { breed -> breed.name }
    val c = breeds.map { breed -> breed.name }
    val d = breeds.map { it.name }

    println(a)
    println(a == b && b == c && c == d)
}
