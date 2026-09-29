package com.gal.traveldna.ui.home

import com.gal.traveldna.model.Difficulty
import com.gal.traveldna.model.TripStyle

data class HomeUiState (
    val selectedStyles: Set<TripStyle> = emptySet(),
    val requestedDifficulty: Difficulty?=null,
    val destination: String="",
    val duration:Int=0,
    val travelerIds: List<String> = emptyList(),
    val budget:Int ?=null

)