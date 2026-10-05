package com.gal.traveldna.data.repository

import com.gal.traveldna.data.local.UserPreferencesDataSource
import com.gal.traveldna.model.TravelProfile

class ProfileRepository( private val userDataSource: UserPreferencesDataSource){
    suspend fun saveProfile(profile: TravelProfile){
        userDataSource.saveProfile(profile)
    }
    val profileFlow = userDataSource.profileFlow
    val onboardingCompletedFlow =
        userDataSource.onboardingCompletedFlow
    suspend fun clearProfile(){
        userDataSource.clearProfile()
    }
}