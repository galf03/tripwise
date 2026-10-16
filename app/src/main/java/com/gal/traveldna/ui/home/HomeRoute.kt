package com.gal.traveldna.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Connects the [HomeViewModel] to the [HomeScreen].
 *
 * This composable acts as the state and event-handling layer for the home screen.
 * It retrieves the current [HomeUiState] from [HomeViewModel] using
 * [collectAsStateWithLifecycle], and passes that state to [HomeScreen].
 *
 * It also connects user actions from the UI to the corresponding functions
 * in [HomeViewModel], including:
 *
 * - Changing the selected trip styles.
 * - Changing the requested difficulty.
 * - Updating the destination.
 * - Updating the trip duration.
 * - Adding travelers.
 * - Updating the budget.
 *
 * The [HomeScreen] itself does not directly interact with the ViewModel.
 * Instead, it receives the current state and callback functions from this route.
 *
 * @param homeViewModel The ViewModel that manages the state and logic of the home screen.
 * By default, it is obtained using [viewModel].
 *
 * @param onExplore Callback triggered when the user chooses to explore or continue
 * with the current trip request. Navigation or trip-building logic can be connected
 * to this callback.
 */
@Composable
fun HomeRoute(
    homeViewModel: HomeViewModel = viewModel(),
    onExplore: () -> Unit = {}
) {
    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        onStyleChange = homeViewModel::toggleStyle,
        onDifficultyChange = homeViewModel::updateDifficulty,
        onDestinationChange = homeViewModel::updateDestination,
        onDurationChange = homeViewModel::updateDuration,
        onAddTraveler = homeViewModel::addTraveler,
        onBudgetChange = homeViewModel::updateBudget,
        onExplore = onExplore,
        onRemoveTraveler = homeViewModel::removeTraveler
    )
}