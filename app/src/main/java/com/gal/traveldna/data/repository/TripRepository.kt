package com.gal.traveldna.data.repository

import com.gal.traveldna.model.TripRequest

class TripRepository {

    private var currentTripRequest: TripRequest? = null

    fun saveTripRequest(tripRequest: TripRequest) {
        currentTripRequest = tripRequest
    }

    fun getCurrentTripRequest(): TripRequest? {
        return currentTripRequest
    }

    fun clearTripRequest() {
        currentTripRequest = null
    }
}