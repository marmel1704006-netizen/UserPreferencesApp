package com.example.marsphotos.network

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

/**
 * Цей клас описує одну фотографію Марса, яка приходить з сервера.
 * Анотація @Serializable дозволяє конвертувати JSON-текст у цей об'єкт.
 */
@Serializable
data class MarsPhoto(
    val id: String,
    // На сервері поле називається "img_src", а ми перейменовуємо його в красиве imgSrc для Kotlin
    @SerialName(value = "img_src")
    val imgSrc: String
)
