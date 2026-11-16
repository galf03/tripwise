package com.gal.traveldna.ui.tripPlanning

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gal.traveldna.data.repository.TripRepository

@Composable
fun TripPlanningRoute(
    tripRepository: TripRepository
) {

    val factory = remember(tripRepository) {
        TripPlanningViewModelFactory(tripRepository)
    }

    val tripPlanningViewModel: TripPlanningViewModel = viewModel(
        factory = factory
    )

    val uiState by
    tripPlanningViewModel.uiState.collectAsStateWithLifecycle()


    LaunchedEffect(Unit) {
        tripPlanningViewModel.buildTrip()
    }


    TripPlanningScreen(
        uiState = uiState,
        onRetry = {
            tripPlanningViewModel.retry()
        }
    )
}