package com.example.a30days.Data


import com.example.a30days.R
import com.example.a30days.model.Day

object RepoActi {
    val info = listOf(
        Day(
            actividad = R.string.actividad1,
            descripcion = R.string.descripcion1,
            imagen = R.drawable.leer,
            numerodia = 1,
        ),
        Day(
            actividad = R.string.actividad2,
            descripcion = R.string.descripcion2,
            imagen = R.drawable.correr,
            numerodia = 2,
        ),
        Day(
            actividad = R.string.actividad3,
            descripcion = R.string.descripcion3,
            imagen = R.drawable.meditar,
            numerodia = 3,
        ),
    )
    }