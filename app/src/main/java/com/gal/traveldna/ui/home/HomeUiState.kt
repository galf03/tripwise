package com.gal.traveldna.ui.home

import com.gal.traveldna.model.Difficulty
import com.gal.traveldna.model.Duration
import com.gal.traveldna.model.Traveler
import com.gal.traveldna.model.TripStyle

data class HomeUiState (
    val selectedStyles: Set<TripStyle> = emptySet(),
    val requestedDifficulty: Difficulty?=null,
    val destination: String="",
    val duration: Duration?=null,
    val travelers: List<Traveler> = emptyList(),
    val budget:Int ?=null
)
{
    val canExplore: Boolean
        get()=destination.isNotBlank()&&duration !=null&&travelers.size>0&&selectedStyles.size>0
}