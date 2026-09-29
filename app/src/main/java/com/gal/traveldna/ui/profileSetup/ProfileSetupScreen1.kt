package com.gal.traveldna.ui.profileSetup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gal.traveldna.model.Difficulty


/**
 * Displays the first step of the TravelDNA profile setup questionnaire.
 *
 * This screen collects the user's initial travel preferences for nature,
 * hiking, water, food, history, and preferred trip difficulty.
 *
 * Each preference is displayed as a score from 1 to 5 using selectable
 * filter chips. The currently selected values are read from [uiState],
 * while changes are reported to the parent route through callback functions.
 *
 * The preferred difficulty is selected using a single-choice segmented
 * control based on the available [Difficulty] values.
 *
 * The screen does not directly interact with [ProfileViewModel].
 * Instead, it receives the current state and callback functions from
 * [ProfileSetupRoute].
 *
 * The layout direction is explicitly set to left-to-right so that the
 * questionnaire keeps its English layout even when the Android device
 * uses a right-to-left language.
 *
 * @param uiState The current profile setup state containing the user's
 * selected preference values.
 * @param onNatureChange Callback invoked when the nature preference changes.
 * @param onHikingChange Callback invoked when the hiking preference changes.
 * @param onWaterChange Callback invoked when the water preference changes.
 * @param onFoodChange Callback invoked when the food preference changes.
 * @param onHistoryChange Callback invoked when the history preference changes.
 * @param onDifficultyChange Callback invoked when the preferred [Difficulty] changes.
 * @param onNext Callback invoked when the user presses the Next button
 * to continue to the second profile setup step.
 */
@Composable
fun ProfileSetupScreen1(
    uiState: ProfileUiState,
    onNatureChange: (Int) -> Unit,
    onHikingChange: (Int) -> Unit,
    onWaterChange: (Int) -> Unit,
    onFoodChange: (Int) -> Unit,
    onHistoryChange: (Int) -> Unit,
    onDifficultyChange: (Difficulty) -> Unit,
    onNext: () -> Unit
) {

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Ltr
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Spacer(
                modifier = Modifier.height(40.dp)
            )

            Text(
                text = "Please fill your travel preferences:",
                fontSize = 20.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            Text(
                text = "Profile Setup 1/3",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )


            // Nature
            Text(
                text = "  Nature",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.nature == score,
                        onClick = {
                            onNatureChange(score)
                        },
                        label = {
                            Text(score.toString())
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )


            // Hiking
            Text(
                text = "  Hiking",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.hiking == score,
                        onClick = {
                            onHikingChange(score)
                        },
                        label = {
                            Text(score.toString())
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )


            // Water
            Text(
                text = "  Water",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.water == score,
                        onClick = {
                            onWaterChange(score)
                        },
                        label = {
                            Text(score.toString())
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )


            // Food
            Text(
                text = "  Food",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.food == score,
                        onClick = {
                            onFoodChange(score)
                        },
                        label = {
                            Text(score.toString())
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )


            // History
            Text(
                text = "  History",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.history == score,
                        onClick = {
                            onHistoryChange(score)
                        },
                        label = {
                            Text(score.toString())
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )


            // Difficulty
            Text(
                text = "  Preferred Difficulty",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {

                val difficulties = listOf(
                    Difficulty.EASY,
                    Difficulty.MEDIUM,
                    Difficulty.HARD
                )

                difficulties.forEachIndexed { index, difficulty ->

                    SegmentedButton(
                        selected = uiState.difficulty == difficulty,
                        onClick = {
                            onDifficultyChange(difficulty)
                        },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = index,
                            count = difficulties.size
                        )
                    ) {

                        Text(
                            text = when (difficulty) {
                                Difficulty.EASY -> "Easy"
                                Difficulty.MEDIUM -> "Medium"
                                Difficulty.HARD -> "Hard"
                            }
                        )
                    }
                }
            }


            // לוקח את כל המקום שנשאר ודוחף את Next למטה
            Spacer(
                modifier = Modifier.weight(1f)
            )


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 20.dp
                    )
            ) {

                Button(
                    onClick = {
                        onNext()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0D47A1),
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {

                    Text(
                        text = "Next",
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}


/**
 * Preview of [ProfileSetupScreen1] using a compact Android screen size.
 *
 * A default [ProfileUiState] and empty callbacks are supplied so that
 * the screen can be previewed without creating a real [ProfileViewModel].
 */
@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
fun ProfileSetupScreen1SmallPreview() {

    ProfileSetupScreen1(
        uiState = ProfileUiState(),
        onNatureChange = {},
        onHikingChange = {},
        onWaterChange = {},
        onFoodChange = {},
        onHistoryChange = {},
        onDifficultyChange = {},
        onNext = {}
    )
}


/**
 * Preview of [ProfileSetupScreen1] using a larger Android screen size.
 *
 * This preview helps verify the questionnaire layout on a taller and wider
 * device without running the application.
 */
@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 915
)
@Composable
fun ProfileSetupScreen1LargePreview() {

    ProfileSetupScreen1(
        uiState = ProfileUiState(),
        onNatureChange = {},
        onHikingChange = {},
        onWaterChange = {},
        onFoodChange = {},
        onHistoryChange = {},
        onDifficultyChange = {},
        onNext = {}
    )
}