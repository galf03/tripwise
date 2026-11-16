package com.gal.traveldna.model

import java.time.LocalTime


data class TripRequest(
    val destination: String,
    val durationMinutes: Int,
    val startTime: LocalTime= LocalTime.of(9,0),
    val selectedTripStyle: Set<TripStyle>,
    val travelers:List<Traveler>,
    val budgetLevel: Int?,
    val difficulty: Difficulty,





)