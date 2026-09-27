package com.gal.traveldna.ui.profileSetup

import androidx.lifecycle.ViewModel
import com.gal.traveldna.model.Difficulty
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.gal.traveldna.model.TravelProfile


class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())

    val uiState = _uiState.asStateFlow()

    fun updateNature(score: Int) {
        _uiState.value = _uiState.value.copy(
            nature = score
        )
    }

    fun updateHiking(score: Int) {
        _uiState.value = _uiState.value.copy(
            hiking = score
        )
    }

    fun updateWater(score: Int) {
        _uiState.value = _uiState.value.copy(
            water = score
        )
    }

    fun updateFood(score: Int) {
        _uiState.value = _uiState.value.copy(
            food = score
        )
    }

    fun updateHistory(score: Int) {
        _uiState.value = _uiState.value.copy(
            history = score
        )
    }

    fun updateRelax(score: Int) {
        _uiState.value = _uiState.value.copy(
            relax = score
        )
    }

    fun updateAdventure(score: Int) {
        _uiState.value = _uiState.value.copy(
            adventure = score
        )
    }
    fun updateDifficulty(dif: Difficulty) {
        _uiState.value = _uiState.value.copy(
            difficulty = dif
        )
    }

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
            difficulty = state.difficulty
        )
    }
    }





