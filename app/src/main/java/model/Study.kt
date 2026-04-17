package com.utp_elsyaliffiasironyputri_2417051025.model
import androidx.annotation.DrawableRes

data class Study(
    val nama: String,
    val deskripsi: String,
    @DrawableRes val imageRes: Int
)

