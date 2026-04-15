package com.example.newsapp.util

import androidx.compose.ui.graphics.Color
import kotlin.random.Random

class GenerateRandomColors {

    fun getRandomColor(): Color {
        return Color(
            red = Random.nextFloat(),
            green = Random.nextFloat(),
            blue = Random.nextFloat(),
            alpha = 1.0f
        )
    }


}