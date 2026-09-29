package com.gal.traveldna.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gal.traveldna.ui.home.HomeRoute
import com.gal.traveldna.ui.profileSetup.ProfileSetupRoute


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
 * This composable creates and manages the application's [NavController]
 * and defines the available destinations inside the [NavHost].
 *
 * The application currently contains two main destinations:
 *
 * - [PROFILE_SETUP] - Displays the initial user travel-preference setup flow.
 * - [HOME] - Displays the main TravelDNA home screen.
 *
 * The profile setup screen is used as the initial destination. When the user
 * finishes the profile setup, the navigation controller moves to the home
 * destination.
 *
 * When navigating to the home screen, the profile setup destination is removed
 * from the back stack using `popUpTo` with `inclusive = true`. This prevents the
 * user from returning to the onboarding flow by pressing the Android back button
 * after completing the setup.
 *
 * `launchSingleTop` is enabled to prevent multiple copies of the home destination
 * from being added to the top of the navigation stack.
 */
@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PROFILE_SETUP
    ) {

        composable(PROFILE_SETUP) {

            ProfileSetupRoute(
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