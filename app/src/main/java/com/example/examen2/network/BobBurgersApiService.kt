package com.example.examen2.network

import com.example.examen2.data.Character
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

// URL base oficial limpia para evitar duplicaciones
private const val BASE_URL = "https://bobsburgers-api.herokuapp.com/"

interface BobBurgersApiService {
    @GET("characters")
    suspend fun getCharacters(
        @Query("limit") limit: Int = 500
    ): List<Character>
}

object BobBurgersApi {
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(BASE_URL)
        .client(client)
        .build()

    val service: BobBurgersApiService by lazy {
        retrofit.create(BobBurgersApiService::class.java)
    }
}
