package com.gal.traveldna.ui.tripPlanning

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.gal.traveldna.data.repository.TripRepository

class TripPlanningViewModelFactory(
    private val tripRepository: TripRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                TripPlanningViewModel::class.java
            )
        ) {

            @Suppress("UNCHECKED_CAST")
            return TripPlanningViewModel(
                tripRepository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}