package bg.aubg.androidinaction.data

import android.content.res.AssetManager
import android.util.Log
import bg.aubg.androidinaction.domain.Breed
import bg.aubg.androidinaction.domain.toDomain
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException

/** The only place that knows where the breeds come from. */
class BreedRepository(private val api: DogApi, private val assets: AssetManager) {
    private var cache: List<Breed>? = null

    suspend fun getBreeds(): List<Breed> {
        cache?.let {
            Log.d("Network", "From the cache")
            return it
        }
        return try {
            Log.d("Network", "GET /v1/breeds")
            val breeds = api.getBreeds(limit = 100).map { it.toDomain() }
            cache = breeds
            breeds
        } catch (e: HttpException) {
            Log.d("Network", "HTTP ${e.code()}, showing the bundled breeds")
            loadBundled()
        }
    }

    private suspend fun loadBundled(): List<Breed> = withContext(Dispatchers.IO) {
        val text = assets.open("breeds.json").bufferedReader().use { it.readText() }
        dogJson.decodeFromString<List<BreedDto>>(text).map { it.toDomain() }
    }
}
