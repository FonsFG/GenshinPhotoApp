package com.mexiti.catphotoapp.network


import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.mexiti.catphotoapp.model.GenshinModel
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val BASE_URL = "https://genshin.jmp.blue/"
private val retrofit = Retrofit.Builder()
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()

interface GenshinApiServer{
    @GET("characters")
    suspend fun getPhotos(): List<String>
}

object GenshinApi{
    val retrofitService: GenshinApiServer by lazy {
        retrofit.create(GenshinApiServer::class.java)
    }
}