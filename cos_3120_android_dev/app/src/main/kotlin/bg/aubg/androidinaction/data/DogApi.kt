package bg.aubg.androidinaction.data

import retrofit2.http.GET
import retrofit2.http.Query

/** The request, written as a function. Retrofit does the HTTP. */
interface DogApi {
    @GET("v1/breeds")
    suspend fun getBreeds(@Query("limit") limit: Int): List<BreedDto>
}
