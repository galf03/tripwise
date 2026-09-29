package com.gal.traveldna.ui.profileSetup
import com.gal.traveldna.model.Difficulty




data class ProfileUiState(
    val nature: Int = 3,
    val hiking: Int = 3,
    val water: Int = 3,
    val museum: Int = 3,
    val bars: Int = 3,
    val food: Int = 3,
    val history: Int = 3,
    val relax: Int = 3,
    val surprise: Int = 3,
    val adventure: Int = 3,
    val viewpoints: Int = 3,
    val shopping: Int = 3,
    val nightlife: Int = 3,
    val culture: Int = 3,
    val photography: Int = 3,
    val difficulty: Difficulty= Difficulty.MEDIUM,
    val currentStep:Int=1

)