package com.gal.traveldna.ui.home

import androidx.lifecycle.ViewModel
import com.gal.traveldna.model.Difficulty
import com.gal.traveldna.model.Duration
import com.gal.traveldna.model.TripStyle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import android.util.Log
import com.gal.traveldna.model.Traveler
import com.gal.traveldna.model.TripRequest
import kotlinx.coroutines.flow.update
import java.util.UUID

/**
 * ViewModel responsible for managing the state and user interactions
 * of the TravelDNA home screen.
 *
 * The ViewModel stores the current [HomeUiState] inside a [MutableStateFlow]
 * and exposes it as a read-only StateFlow through [uiState].
 *
 * The home screen can update the current trip request through the functions
 * provided by this ViewModel, including:
 *
 * - Selecting or deselecting trip styles.
 * - Updating the requested trip difficulty.
 * - Updating the trip destination.
 * - Updating the trip duration.
 * - Adding or removing travelers.
 * - Updating the trip budget.
 *
 * The UI does not modify the state directly. Instead, it sends user actions
 * to this ViewModel, which creates an updated copy of [HomeUiState].
 */
class HomeViewModel: ViewModel() {

    /**
     * Internal mutable state of the home screen.
     *
     * This property is private so that state changes can only be performed
     * through the functions defined inside this ViewModel.
     */
    private val _uiState = MutableStateFlow(HomeUiState())

    /**
     * Read-only state exposed to the UI.
     *
     * The home route observes this StateFlow and passes the latest
     * [HomeUiState] to the home screen.
     */
    val uiState = _uiState.asStateFlow()

    private fun buildTripRequest(
        state:HomeUiState): TripRequest{
    return TripRequest(
        destination = state.destination,
        durationMinutes = state.duration.minutes,
        selectedTripStyle = state.selectedStyles,
        travelers = state.travelers,
        budgetLevel = state.budget,
        difficulty = state.requestedDifficulty


    )}


    /**
     * Toggles the selection state of the provided trip style.
     *
     * If [style] is already present in the selected styles, it is removed.
     * Otherwise, it is added to the current set of selected styles.
     *
     * @param style The [TripStyle] selected or deselected by the user.
     */
    fun toggleStyle(style: TripStyle) {
        val styles=_uiState.value.selectedStyles


        if (style in styles) {
            _uiState.value = _uiState.value.copy(
                selectedStyles = styles-style)
        } else {
            _uiState.value = _uiState.value.copy(
                selectedStyles = styles+style)
        }
    }

    /**
     * Updates the difficulty requested for the current trip.
     *
     * A null value represents a trip request without a specific difficulty
     * override.
     *
     * @param difficulty The requested [Difficulty], or null if no specific
     * difficulty is selected.
     */
    fun updateDifficulty(difficulty: Difficulty){
        _uiState.value = _uiState.value.copy(
            requestedDifficulty=difficulty
        )

    }

    /**
     * Updates the destination of the current trip request.
     *
     * @param destination The destination entered or selected by the user.
     */
    fun updateDestination(destination: String){
        _uiState.value = _uiState.value.copy(
            destination = destination
        )
        Log.d(
            "TravelDNA",
            "Destination: ${_uiState.value.destination}"
        )
    }

    /**
     * Updates the requested duration of the trip.
     *
     * @param duration The new duration value for the current trip request.
     */
    fun updateDuration(duration: Duration){
        _uiState.value = _uiState.value.copy(
            duration = duration
        )

        Log.d(
            "TravelDuration",
            "duration: ${_uiState.value.duration}"
        )
    }

    /**
     * Adds a traveler to the current trip request.
     *
     * Creates a traveler with a unique ID and the provided name.
     * Travelers may have the same name because each has a unique ID.
     * Blank names are not allowed.
     *
     * @param name The name of the traveler to add.
     */
    fun addTraveler(name: String) {
        val cleanTraveler = name.trim()

        if (cleanTraveler.isBlank()) return

        val newTraveler = Traveler(
            id = UUID.randomUUID().toString(),
            name = cleanTraveler
        )

        _uiState.update { currentState ->
            currentState.copy(
                travelers = currentState.travelers + newTraveler
            )
        }
    }

    /**
     * Removes a traveler from the current trip request.
     *
     * @param id The unique identifier of the traveler to remove.
     */
    fun removeTraveler(id: String) {
        _uiState.update { currentState ->
            currentState.copy(
                travelers = currentState.travelers.filter {
                    it.id != id
                }
            )
        }
    }

    /**
     * Updates the budget of the current trip request.
     *
     * A null value represents a trip request without a specified budget.
     *
     * @param budget The new budget value, or null if no budget is defined.
     */
    fun updateBudget(budget: Int?){
        _uiState.update { currentState->currentState.copy(budget=budget) }

    }
    fun submitTripRequest(): TripRequest?{
        val currentState = uiState.value
        val canExplore=currentState.canExplore
        if(canExplore){
            return buildTripRequest(currentState)
        }
        else{
            return null
        }

    }

}