package com.gal.traveldna.ui.tripPlanning

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gal.traveldna.data.mock.MockTripData
import com.gal.traveldna.data.repository.TripRepository
import com.gal.traveldna.model.TripGenerationState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TripPlanningViewModel(
    private val tripRepository: TripRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<TripGenerationState>(
            TripGenerationState.Idle
        )

    val uiState = _uiState.asStateFlow()


    fun buildTrip() {

        viewModelScope.launch {

            val request = tripRepository.getCurrentTripRequest()

            if (request == null) {
                _uiState.value = TripGenerationState.Error(
                    message = "No trip request was found"
                )
                return@launch
            }

            _uiState.value =
                TripGenerationState.Loading

            try {

                // Temporary delay to simulate a real API/backend request
                delay(1500)

                // Temporary mock result. The request destination and duration are
                // already carried into the result so the planning screen uses the
                // trip that the user actually submitted.
                val mockTrip = MockTripData.createJerusalemTrip()

                val trip = mockTrip.copy(
                    destination = request.destination,
                    durationMinutes = request.durationMinutes
                )

                _uiState.value =
                    TripGenerationState.Success(trip)

            } catch (e: Exception) {

                _uiState.value =
                    TripGenerationState.Error(
                        message = e.message
                            ?: "Could not build trip"
                    )
            }
        }
    }


    fun retry() {
        buildTrip()
    }
}