package com.example.pratham_chikitse.data

import androidx.annotation.DrawableRes

data class Emergency(
    val id: String,
    val titleEn: String,
    val titleKn: String,
    @DrawableRes val iconRes: Int,
    val steps: List<EmergencyStep>
)

data class EmergencyStep(
    val instructionEn: String,
    val instructionKn: String,
    @DrawableRes val imageRes: Int? = null,
    val isCaution: Boolean = false
)

data class Hospital(
    val name: String,
    val address: String,
    val phone: String,
    val distance: String
)
