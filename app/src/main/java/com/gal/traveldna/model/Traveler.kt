package com.gal.traveldna.model

data class Traveler(
    val id: String,
    val name:String,
    val nickname: String = "",
    val userId: String? = null,
    val profile: TravelProfile? = null

)
