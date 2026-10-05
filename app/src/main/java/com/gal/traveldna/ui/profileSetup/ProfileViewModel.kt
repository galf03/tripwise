package com.gal.traveldna.ui.profileSetup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gal.traveldna.data.repository.ProfileRepository
import com.gal.traveldna.model.Difficulty
import com.gal.traveldna.model.TravelProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


/**
 * ViewModel responsible for managing the state and user interactions
 * of the TravelDNA profile setup flow.
 *
 * The ViewModel stores the current [ProfileUiState] inside a [MutableStateFlow]
 * and exposes it as a read-only StateFlow through [uiState].
 *
 * Each update function modifies a specific travel preference by creating
 * a new copy of the current [ProfileUiState].
 *
 * The ViewModel also manages the current onboarding step and can create
 * a final [TravelProfile] object from the values collected during the
 * profile setup questionnaire.
 */
class ProfileViewModel(
    private val repository: ProfileRepository
) : ViewModel() {
    /**
     * Internal mutable state of the profile setup flow.
     *
     * This state is private so that updates can only be performed through
     * the functions defined inside this ViewModel.
     */
    private val _uiState = MutableStateFlow(ProfileUiState())

    /**
     * Read-only version of the current profile setup state.
     *
     * UI layers observe this state and receive updates whenever one of the
     * profile preference values changes.
     */
    val uiState = _uiState.asStateFlow()

    /**
     * Updates the user's nature preference score.
     *
     * @param score The new nature preference score.
     */
    fun updateNature(score: Int) {
        _uiState.value = _uiState.value.copy(
            nature = score
        )
    }

    /**
     * Updates the user's hiking preference score.
     *
     * @param score The new hiking preference score.
     */
    fun updateHiking(score: Int) {
        _uiState.value = _uiState.value.copy(
            hiking = score
        )
    }

    /**
     * Updates the user's water-related activity preference score.
     *
     * @param score The new water preference score.
     */
    fun updateWater(score: Int) {
        _uiState.value = _uiState.value.copy(
            water = score
        )
    }

    /**
     * Updates the user's food preference score.
     *
     * @param score The new food preference score.
     */
    fun updateFood(score: Int) {
        _uiState.value = _uiState.value.copy(
            food = score
        )
    }

    /**
     * Updates the user's history preference score.
     *
     * @param score The new history preference score.
     */
    fun updateHistory(score: Int) {
        _uiState.value = _uiState.value.copy(
            history = score
        )
    }

    /**
     * Updates the user's relaxation preference score.
     *
     * @param score The new relaxation preference score.
     */
    fun updateRelax(score: Int) {
        _uiState.value = _uiState.value.copy(
            relax = score
        )
    }

    /**
     * Updates the user's adventure preference score.
     *
     * @param score The new adventure preference score.
     */
    fun updateAdventure(score: Int) {
        _uiState.value = _uiState.value.copy(
            adventure = score
        )
    }

    /**
     * Updates the user's preferred trip difficulty.
     *
     * @param dif The newly selected [Difficulty].
     */
    fun updateDifficulty(dif: Difficulty) {
        _uiState.value = _uiState.value.copy(
            difficulty = dif
        )
    }

    /**
     * Updates the user's museum preference score.
     *
     * @param score The new museum preference score.
     */
    fun updateMuseum(score: Int) {
        _uiState.value = _uiState.value.copy(
            museum = score
        )
    }

    /**
     * Updates the user's bars preference score.
     *
     * @param score The new bars preference score.
     */
    fun updateBars(score: Int) {
        _uiState.value = _uiState.value.copy(
            bars = score
        )
    }

    /**
     * Updates the user's viewpoints preference score.
     *
     * @param score The new viewpoints preference score.
     */
    fun updateViewPoints(score: Int) {
        _uiState.value = _uiState.value.copy(
            viewpoints = score
        )
    }

    /**
     * Updates the user's shopping preference score.
     *
     * @param score The new shopping preference score.
     */
    fun updateShopping(score: Int) {
        _uiState.value = _uiState.value.copy(
            shopping = score
        )
    }

    /**
     * Updates the user's culture preference score.
     *
     * @param score The new culture preference score.
     */
    fun updateCulture(score: Int) {
        _uiState.value = _uiState.value.copy(
            culture = score
        )
    }

    /**
     * Updates the user's surprise preference score.
     *
     * @param score The new surprise preference score.
     */
    fun updateSurprise(score: Int) {
        _uiState.value = _uiState.value.copy(
            surprise = score
        )
    }

    /**
     * Updates the user's nightlife preference score.
     *
     * @param score The new nightlife preference score.
     */
    fun updateNightLife(score: Int) {
        _uiState.value = _uiState.value.copy(
            nightlife = score
        )
    }

    /**
     * Updates the user's photography preference score.
     *
     * @param score The new photography preference score.
     */
    fun updatePhotography(score: Int) {
        _uiState.value = _uiState.value.copy(
            photography = score
        )
    }

    /**
     * Updates the current step of the profile setup questionnaire.
     *
     * The value determines which profile setup screen is displayed by
     * [ProfileSetupRoute].
     *
     * @param score The new profile setup step number.
     */
    fun updateCurrentStep(score: Int) {
        _uiState.value = _uiState.value.copy(
            currentStep = score
        )
    }



    /**
     * Creates a [TravelProfile] from the current profile setup state.
     *
     * The function reads all preference values stored in [ProfileUiState]
     * and converts them into a complete [TravelProfile] object.
     *
     * @return A [TravelProfile] containing the user's current travel preferences.
     */
    fun createProfile(): TravelProfile{
        val state = _uiState.value

        return TravelProfile(
            nature = state.nature,
            hiking = state.hiking,
            water = state.water,
            museum = state.museum,
            bars = state.bars,
            food = state.food,
            history = state.history,
            relax = state.relax,
            surprise = state.surprise,
            adventure = state.adventure,
            viewpoints = state.viewpoints,
            shopping = state.shopping,
            nightlife = state.nightlife,
            culture = state.culture,
            photography = state.photography,
            difficulty = state.difficulty,

        )
    }

    fun saveProfile(onSaved: () -> Unit) {
        val profile = createProfile()

        viewModelScope.launch {
            repository.saveProfile(profile)
            onSaved()
        }
    }

}




