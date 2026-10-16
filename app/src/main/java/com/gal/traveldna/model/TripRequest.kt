package com.gal.traveldna.model



data class TripRequest(
    val destination: String,
    val durationMinutes: Int,
    val selectedTripStyle: Set<TripStyle>,
    val travelers:List<Traveler>,
    val budgetLevel: Int?,
    val difficulty: Difficulty,




)