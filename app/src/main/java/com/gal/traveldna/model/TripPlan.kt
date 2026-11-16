package com.gal.traveldna.model


data class TripPlan(
    val destination: String,
    val durationMinutes: Int,
    val estimatedCost: Float,
    val stops:List<TripStop>,

)
