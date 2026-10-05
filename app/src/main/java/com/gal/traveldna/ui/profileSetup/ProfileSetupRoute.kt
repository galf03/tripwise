package com.gal.traveldna.ui.profileSetup


import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.gal.traveldna.data.local.UserPreferencesDataSource
import com.gal.traveldna.data.repository.ProfileRepository


/**
 * Connects the profile setup flow to [ProfileViewModel].
 *
 * This composable acts as the state and event-handling layer for the
 * TravelDNA onboarding questionnaire.
 *
 * It observes the current [ProfileUiState] from [ProfileViewModel] using
 * [collectAsStateWithLifecycle] and decides which profile setup screen
 * should currently be displayed according to `uiState.currentStep`.
 *
 * The profile setup flow contains three steps:
 *
 * - Step 1 displays [ProfileSetupScreen1].
 * - Step 2 displays [ProfileSetupScreen2].
 * - Step 3 displays [ProfileSetupScreen3].
 *
 * Each screen receives the current UI state together with callback functions
 * that are connected to the corresponding update functions in
 * [ProfileViewModel].
 *
 * Navigation between the three profile setup steps is handled by updating
 * `currentStep` inside the ViewModel.
 *
 * When the user completes the third and final step, [onFinish] is invoked.
 * The parent navigation layer can then use this callback to navigate from
 * the profile setup flow to another destination, such as the home screen.
 *
 * @param onFinish Callback invoked when the user completes the final profile
 * setup step.
 * @param profileViewModel The ViewModel responsible for storing and updating
 * the profile setup state. By default, it is obtained using [viewModel].
 */

@Composable
fun ProfileSetupRoute(
    repository: ProfileRepository,
    onFinish: () -> Unit
) {




    val factory = remember(repository) {
        ProfileViewModelFactory(repository)
    }

    val profileViewModel: ProfileViewModel = viewModel(
        factory = factory
    )

    val uiState by profileViewModel.uiState.collectAsStateWithLifecycle()
    when (uiState.currentStep) {
        1 -> {
            ProfileSetupScreen1(
                uiState = uiState,
                onNatureChange = profileViewModel::updateNature,
                onHikingChange = profileViewModel::updateHiking,
                onWaterChange = profileViewModel::updateWater,
                onFoodChange = profileViewModel::updateFood,
                onHistoryChange = profileViewModel::updateHistory,
                onDifficultyChange = profileViewModel::updateDifficulty,
                onNext = {
                    profileViewModel.updateCurrentStep(2)
                })

        }

        2 -> {
            ProfileSetupScreen2(
                uiState = uiState,
                onMuseumsChange = profileViewModel::updateMuseum,
                onBarsChange = profileViewModel::updateBars,
                onPhotographyChange = profileViewModel::updatePhotography,
                onViewPointsChange = profileViewModel::updateViewPoints,
                onShoppingChange = profileViewModel::updateShopping,
                onBack = {
                    profileViewModel.updateCurrentStep(1)
                },
                onNext = {
                    profileViewModel.updateCurrentStep(3)
                })

        }

        3 -> {
            ProfileSetupScreen3(
                uiState = uiState,
                onCultureChange = profileViewModel::updateCulture,
                onRelaxChange = profileViewModel::updateRelax,
                onAdventureChange = profileViewModel::updateAdventure,
                onSurpriseChange = profileViewModel::updateSurprise,
                onNightlifeChange = profileViewModel::updateNightLife,
                onBack = {
                    profileViewModel.updateCurrentStep(2)
                },
                onFinish = {
                    profileViewModel.saveProfile {
                        onFinish()
                    }

                })


        }


    }}