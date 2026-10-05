package com.gal.traveldna.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gal.traveldna.data.local.UserPreferencesDataSource
import com.gal.traveldna.data.repository.ProfileRepository
import com.gal.traveldna.ui.home.HomeRoute
import com.gal.traveldna.ui.profileSetup.ProfileSetupRoute
import kotlinx.coroutines.flow.first
import android.util.Log
import kotlinx.coroutines.flow.first


/**
 * Navigation route used for the initial TravelDNA profile setup flow.
 */
private const val PROFILE_SETUP = "profile_setup"

/**
 * Navigation route used for the main home screen of the application.
 */
private const val HOME = "home"


/**
 * Defines the main navigation flow of the TravelDNA application.
 *
 * This composable creates and manages the application's NavController
 * and determines whether the user should start at the profile setup flow
 * or directly at the home screen.
 *
 * The initial destination depends on whether the user has already completed
 * the onboarding process.
 */
@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val context = LocalContext.current.applicationContext

    val repository = remember {
        ProfileRepository(
            UserPreferencesDataSource(context)
        )
    }


    // null = עדיין לא קראנו את DataStore
    var startDestination by remember {
        mutableStateOf<String?>(null)
    }


    // קורא פעם אחת האם המשתמש כבר סיים onboarding
    LaunchedEffect(repository) {

        val onboardingCompleted =
            repository.onboardingCompletedFlow.first()



        startDestination =
            if (onboardingCompleted) {
                HOME
            } else {
                PROFILE_SETUP
            }
    }


    // כל עוד DataStore עדיין נטען, לא יוצרים NavHost
    if (startDestination == null) {
        return
    }


    NavHost(
        navController = navController,
        startDestination = startDestination!!
    ) {

        composable(PROFILE_SETUP) {

            ProfileSetupRoute(
                repository = repository,
                onFinish = {

                    navController.navigate(HOME) {

                        popUpTo(PROFILE_SETUP) {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )
        }


        composable(HOME) {

            HomeRoute()
        }
    }
}