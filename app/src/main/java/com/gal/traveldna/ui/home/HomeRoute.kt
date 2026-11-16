package com.gal.traveldna.ui.home

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gal.traveldna.data.repository.TripRepository

/**
 * Connects the [HomeViewModel] to the [HomeScreen].
 *
 * This composable acts as the state and event-handling layer for the home screen.
 * It retrieves the current [HomeUiState] from [HomeViewModel] using
 * [collectAsStateWithLifecycle], and passes that state to [HomeScreen].
 *
 * It also connects user actions from the UI to the corresponding functions
 * in [HomeViewModel]. When a valid trip request is submitted, the request is
 * stored in [tripRepository] before navigation continues.
 *
 * @param tripRepository Repository used to keep the current trip request.
 * @param onExplore Callback invoked after a valid trip request is created and stored.
 * @param homeViewModel The ViewModel that manages the state and logic of the home screen.
 */
@Composable
fun HomeRoute(
    tripRepository: TripRepository,
    onExplore: () -> Unit,
    homeViewModel: HomeViewModel = viewModel()
) {

    val uiState by
    homeViewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        onStyleChange = homeViewModel::toggleStyle,
        onDifficultyChange = homeViewModel::updateDifficulty,
        onDestinationChange = homeViewModel::updateDestination,
        onDurationChange = homeViewModel::updateDuration,
        onAddTraveler = homeViewModel::addTraveler,
        onBudgetChange = homeViewModel::updateBudget,

        onExplore = {

            val request =
                homeViewModel.submitTripRequest()

            if (request != null) {

                tripRepository.saveTripRequest(
                    request
                )

                Log.d(
                    "TripRequest",
                    request.toString()
                )

                onExplore()
            }
        },

        onRemoveTraveler =
            homeViewModel::removeTraveler
    )
}