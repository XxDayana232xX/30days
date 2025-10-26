package com.example.a30days.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Day(
    @StringRes val actividad: Int,
    @StringRes val descripcion: Int,
    @DrawableRes val imagen: Int,
    val numerodia : Int,
)