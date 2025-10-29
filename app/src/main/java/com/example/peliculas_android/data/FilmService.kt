package com.example.peliculas_android.data

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface FilmService {
    @GET("?apikey=ffbd5ec5")
    suspend fun getAllPicturesByName(@Query("s") s: String): FilmListResponse

    @GET("?apikey=ffbd5ec5")
    suspend fun getPictureById(@Query("i") i: String): Film


    companion object {
        fun getInstace() : FilmService {
            val interceptor = HttpLoggingInterceptor()
            interceptor.setLevel(HttpLoggingInterceptor.Level.BODY)
            val client = OkHttpClient.Builder().addInterceptor(interceptor).build()

            var retrofit: Retrofit = Retrofit.Builder()
                .baseUrl("https://www.omdbapi.com/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            return retrofit.create(FilmService::class.java)
        }
    }
}