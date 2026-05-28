package com.example.marsphotos.network

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

// Базовий URL сервера Google, де лежать фотки Марса
private const val BASE_URL = "https://android-backgrounds.web.app"

// Налаштування конвертера JSON
private val json = Json { ignoreUnknownKeys = true }

// Ініціалізація Retrofit
private val retrofit = Retrofit.Builder()
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()

interface MarsApiService {
    // Нам потрібен GET запит на ендпоінт "photos"
    @GET("photos")
    suspend fun getPhotos(): List<MarsPhoto>
}

// Одиночний об'єкт (Singleton) для публічного доступу до сервісу
object MarsApi {
    val retrofitService: MarsApiService by lazy {
        retrofit.create(MarsApiService::class.java)
    }
}
