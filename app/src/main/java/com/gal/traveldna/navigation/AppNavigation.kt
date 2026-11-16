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
import com.gal.traveldna.data.repository.TripRepository
import com.gal.traveldna.ui.home.HomeRoute
import com.gal.traveldna.ui.profileSetup.ProfileSetupRoute
import com.gal.traveldna.ui.tripPlanning.TripPlanningRoute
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
 * Navigation route used for the trip planning screen.
 */
private const val TRIP_PLANNING = "trip_planning"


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

    val profileRepository = remember {
        ProfileRepository(
            UserPreferencesDataSource(context)
        )
    }

    val tripRepository = remember {
        TripRepository()
    }


    // null = DataStore has not been read yet
    var startDestination by remember {
        mutableStateOf<String?>(null)
    }


    // Checks once whether the user has already completed onboarding
    LaunchedEffect(profileRepository) {

        val onboardingCompleted =
            profileRepository.onboardingCompletedFlow.first()

        startDestination =
            if (onboardingCompleted) {
                HOME
            } else {
                PROFILE_SETUP
            }
    }


    // Do not create the NavHost until DataStore has been read
    if (startDestination == null) {
        return
    }


    NavHost(
        navController = navController,
        startDestination = startDestination!!
    ) {

        composable(PROFILE_SETUP) {

            ProfileSetupRoute(
                repository = profileRepository,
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

            HomeRoute(
                tripRepository = tripRepository,
                onExplore = {
                    navController.navigate(TRIP_PLANNING)
                }
            )
        }


        composable(TRIP_PLANNING) {

            TripPlanningRoute(
                tripRepository = tripRepository
            )
        }
    }
}