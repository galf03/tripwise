package com.gal.traveldna.model

import java.time.LocalTime

data class TripStop(
    val attraction: Attraction,
    val startTime: LocalTime,
    val durationInMinutes: Int,
    val cost: Float) {
    val endTime: LocalTime
        get() = startTime.plusMinutes(durationInMinutes.toLong())

}


