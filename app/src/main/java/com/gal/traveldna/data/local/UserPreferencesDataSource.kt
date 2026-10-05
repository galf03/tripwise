package com.gal.traveldna.data.local

import android.content.Context
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.gal.traveldna.model.Difficulty
import com.gal.traveldna.model.TravelProfile
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(
    name = "user_preferences"
)

private object PreferencesKeys {
    val NATURE_KEY= intPreferencesKey("nature")
    val WATER_KEY=intPreferencesKey("water")
    val HIKING_KEY=intPreferencesKey("hiking")
    val MUSEUM_KEY=intPreferencesKey("museum")
    val BARS_KEY= intPreferencesKey("bars")
    val FOOD_KEY=intPreferencesKey("food")
    val HISTORY_KEY=intPreferencesKey("history")
    val RELAX_KEY=intPreferencesKey("relax")
    val SURPRISE_KEY= intPreferencesKey("surprise")
    val ADVENTURE_KEY=intPreferencesKey("adventure")
    val VIEWPOINTS_KEY=intPreferencesKey("viewpoints")
    val SHOPPING_KEY=intPreferencesKey("shopping")
    val NIGHTLIFE_KEY= intPreferencesKey("nightlife")
    val CULTURE_KEY=intPreferencesKey("culture")
    val PHOTOGRAPHY_KEY=intPreferencesKey("photography")
    val DIFFICULTY_KEY=stringPreferencesKey("difficulty")
    val ONBOARDING_COMPLETED_KEY=booleanPreferencesKey("onboarding_completed")

}

class UserPreferencesDataSource(
    private val context: Context){
    suspend fun saveProfile(settings: TravelProfile){
        context.dataStore.edit { preferences ->
        preferences[PreferencesKeys.NATURE_KEY] = settings.nature
        preferences[PreferencesKeys.HIKING_KEY] = settings.hiking
            preferences[PreferencesKeys.WATER_KEY] = settings.water
            preferences[PreferencesKeys.MUSEUM_KEY] = settings.museum
            preferences[PreferencesKeys.BARS_KEY] = settings.bars
            preferences[PreferencesKeys.FOOD_KEY] = settings.food
            preferences[PreferencesKeys.HISTORY_KEY] = settings.history
            preferences[PreferencesKeys.RELAX_KEY] = settings.relax
            preferences[PreferencesKeys.SURPRISE_KEY] = settings.surprise
            preferences[PreferencesKeys.ADVENTURE_KEY] = settings.adventure
            preferences[PreferencesKeys.VIEWPOINTS_KEY] = settings.viewpoints
            preferences[PreferencesKeys.SHOPPING_KEY] = settings.shopping
            preferences[PreferencesKeys.NIGHTLIFE_KEY] = settings.nightlife
            preferences[PreferencesKeys.CULTURE_KEY] = settings.culture
            preferences[PreferencesKeys.PHOTOGRAPHY_KEY] = settings.photography
            preferences[PreferencesKeys.DIFFICULTY_KEY] = settings.difficulty.name
            preferences[PreferencesKeys.ONBOARDING_COMPLETED_KEY] = true
    }}
    val onboardingCompletedFlow =
        context.dataStore.data.map { preferences ->
            preferences[PreferencesKeys.ONBOARDING_COMPLETED_KEY] ?: false
        }
    val profileFlow=context.dataStore.data.map {
        preferences ->
        TravelProfile(
            nature = preferences[PreferencesKeys.NATURE_KEY] ?: 3,
            hiking = preferences[PreferencesKeys.HIKING_KEY] ?: 3,
            water = preferences[PreferencesKeys.WATER_KEY] ?: 3,
            museum = preferences[PreferencesKeys.MUSEUM_KEY] ?: 3,
            bars = preferences[PreferencesKeys.BARS_KEY] ?: 3,
            food = preferences[PreferencesKeys.FOOD_KEY] ?: 3,
            history = preferences[PreferencesKeys.HISTORY_KEY] ?: 3,
            relax = preferences[PreferencesKeys.RELAX_KEY] ?: 3,
            surprise = preferences[PreferencesKeys.SURPRISE_KEY] ?: 3,
            adventure = preferences[PreferencesKeys.ADVENTURE_KEY] ?: 3,
            viewpoints = preferences[PreferencesKeys.VIEWPOINTS_KEY] ?: 3,
            shopping = preferences[PreferencesKeys.SHOPPING_KEY] ?: 3,
            nightlife = preferences[PreferencesKeys.NIGHTLIFE_KEY] ?: 3,
            culture = preferences[PreferencesKeys.CULTURE_KEY] ?: 3,
            photography = preferences[PreferencesKeys.PHOTOGRAPHY_KEY] ?: 3,
            difficulty = Difficulty.valueOf(
                preferences[PreferencesKeys.DIFFICULTY_KEY]
                    ?: Difficulty.MEDIUM.name
            )
        )
    }
    suspend fun clearProfile() {

        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }




}





