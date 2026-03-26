package com.example.task4.data

import androidx.compose.ui.graphics.Color

data class Place(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val imageUrl: String? = null,
    val rating: Float = 0f,
    val color: Color = Color.Gray // Используем цвет как заглушку для фото
)
