package com.gal.traveldna.data.mock

import com.gal.traveldna.model.Attraction
import com.gal.traveldna.model.Coordinates
import com.gal.traveldna.model.TripPlan
import com.gal.traveldna.model.TripStop
import java.time.LocalTime

object MockTripData {

    fun createJerusalemTrip(): TripPlan {

        val israelMuseum = Attraction(
            id = "mock_israel_museum",
            name = "Israel Museum",
            category = listOf("Museum", "Culture", "History"),
            rating = 4.7f,
            location = Coordinates(
                latitude = 31.7724f,
                longitude = 35.2043f
            ),
            visitDuration = 90,
            price = 54f
        )

        val mahaneYehuda = Attraction(
            id = "mock_mahane_yehuda",
            name = "Mahane Yehuda Market",
            category = listOf("Food", "Market", "Culture"),
            rating = 4.6f,
            location = Coordinates(
                latitude = 31.7857f,
                longitude = 35.2124f
            ),
            visitDuration = 75,
            price = 60f
        )

        val oldCity = Attraction(
            id = "mock_old_city",
            name = "Old City",
            category = listOf("History", "Culture", "Photography"),
            rating = 4.8f,
            location = Coordinates(
                latitude = 31.7767f,
                longitude = 35.2345f
            ),
            visitDuration = 90,
            price = 0f
        )

        val museumStop = TripStop(
            attraction = israelMuseum,
            startTime = LocalTime.of(9, 0),
            durationInMinutes = 90,
            cost = 54f
        )

        val marketStop = TripStop(
            attraction = mahaneYehuda,
            startTime = LocalTime.of(11, 0),
            durationInMinutes = 75,
            cost = 60f
        )

        val oldCityStop = TripStop(
            attraction = oldCity,
            startTime = LocalTime.of(13, 0),
            durationInMinutes = 90,
            cost = 0f
        )

        return TripPlan(
            destination = "Jerusalem",
            durationMinutes = 360,
            estimatedCost = 114f,
            stops = listOf(
                museumStop,
                marketStop,
                oldCityStop
            )
        )
    }
}