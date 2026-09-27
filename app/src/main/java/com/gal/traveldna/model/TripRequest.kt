package com.gal.traveldna.model



data class TripRequest(
    val destination: String,
    val durationMinutes: Int,
    val selectedTripStyle: Set<TripStyle>,
    val numberOfPeople: Int,
    val budgetLevel: Int,
    val difficulty: Difficulty,
    val transportType: String,
    val startTime: String?,
    val withChildren: Boolean,
    val accessibilityNeeded: Boolean
)