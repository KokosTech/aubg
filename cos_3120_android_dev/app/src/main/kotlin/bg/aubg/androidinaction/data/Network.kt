package bg.aubg.androidinaction.data

import bg.aubg.androidinaction.BuildConfig
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object Network {
    private const val BASE_URL = "https://api.thedogapi.com/"

    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .header("x-api-key", BuildConfig.DOG_API_KEY)
                .build()
            chain.proceed(request)
        }
        .build()

    val api: DogApi = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(dogJson.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(DogApi::class.java)
}
