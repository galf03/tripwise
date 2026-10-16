package com.gal.traveldna.ui.home

import com.gal.traveldna.model.Difficulty
import com.gal.traveldna.model.Duration
import com.gal.traveldna.model.Traveler
import com.gal.traveldna.model.TripStyle

data class HomeUiState (
    val selectedStyles: Set<TripStyle> = emptySet(),
    val requestedDifficulty: Difficulty= Difficulty.MEDIUM,
    val destination: String="",
    val duration: Duration= Duration.TWO_HOUR,
    val travelers: List<Traveler> = emptyList(),
    val budget:Int ?=null
)
{
    val canExplore: Boolean
        get()=destination.isNotBlank()&&selectedStyles.size>0
}