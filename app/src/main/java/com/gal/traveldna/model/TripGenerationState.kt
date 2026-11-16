package com.gal.traveldna.model


sealed class TripGenerationState {
    data object  Idle: TripGenerationState()
    data object Loading: TripGenerationState()
    data class Success(
        val trip: TripPlan
    ): TripGenerationState()
    data class Error(
        val message: String
    ): TripGenerationState()
}