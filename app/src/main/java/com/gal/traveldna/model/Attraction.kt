package com.gal.traveldna.model



data class Attraction(
val id:String,
    val name: String,
    val category: List<String>,
    val rating: Float,
    val location: Coordinates,
val visitDuration: Int,
    val price: Float
)