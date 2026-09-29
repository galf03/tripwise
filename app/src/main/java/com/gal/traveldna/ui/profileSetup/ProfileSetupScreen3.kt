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


/**
 * Displays the third and final step of the TravelDNA profile setup questionnaire.
 *
 * This screen collects the user's preferences for culture, relaxation,
 * adventure, surprise, and nightlife.
 *
 * Each preference is represented by a selectable score from 1 to 5.
 * The currently selected values are read from [uiState], while changes
 * are reported through the corresponding callback functions.
 *
 * The screen does not directly communicate with [ProfileViewModel].
 * Instead, it receives its state and event callbacks from [ProfileSetupRoute].
 *
 * The user can return to the previous profile setup step using [onBack].
 * When the user completes the questionnaire, [onFinish] is invoked so that
 * the parent navigation layer can continue to the next application screen.
 *
 * The layout direction is explicitly set to left-to-right so that the screen
 * remains consistent when the Android device is configured to use a
 * right-to-left language.
 *
 * @param uiState The current [ProfileUiState] containing the user's
 * profile preference values.
 * @param onCultureChange Callback invoked when the culture preference changes.
 * @param onRelaxChange Callback invoked when the relaxation preference changes.
 * @param onAdventureChange Callback invoked when the adventure preference changes.
 * @param onSurpriseChange Callback invoked when the surprise preference changes.
 * @param onNightlifeChange Callback invoked when the nightlife preference changes.
 * @param onBack Callback invoked when the user presses the Back button.
 * @param onFinish Callback invoked when the user presses the Finish button
 * and completes the profile setup process.
 */
@Composable
fun ProfileSetupScreen3(
    uiState: ProfileUiState,
    onCultureChange: (Int) -> Unit,
    onRelaxChange: (Int) -> Unit,
    onAdventureChange: (Int) -> Unit,
    onSurpriseChange: (Int) -> Unit,
    onNightlifeChange: (Int) -> Unit,
    onBack: () -> Unit,
    onFinish: () -> Unit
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
                text = "Profile Setup 3/3",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )


            // Culture
            Text(
                text = "  Culture",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.culture == score,
                        onClick = {
                            onCultureChange(score)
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


            // Relax
            Text(
                text = "  Relax",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.relax == score,
                        onClick = {
                            onRelaxChange(score)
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


            // Adventure
            Text(
                text = "  Adventure",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.adventure == score,
                        onClick = {
                            onAdventureChange(score)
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


            // Surprise
            Text(
                text = "  Surprise",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.surprise == score,
                        onClick = {
                            onSurpriseChange(score)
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


            // Nightlife
            Text(
                text = "  Nightlife",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.nightlife == score,
                        onClick = {
                            onNightlifeChange(score)
                        },
                        label = {
                            Text(score.toString())
                        }
                    )
                }
            }


            // דוחף את הכפתורים לתחתית
            Spacer(
                modifier = Modifier.weight(1f)
            )


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 20.dp
                    ),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Button(
                    onClick = {
                        onBack()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0D47A1),
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                ) {

                    Text(
                        text = "Back",
                        textAlign = TextAlign.Center
                    )
                }


                Button(
                    onClick = {
                        onFinish()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0D47A1),
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                ) {

                    Text(
                        text = "Finish",
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}


/**
 * Preview of [ProfileSetupScreen3] using a compact Android screen size.
 *
 * A default [ProfileUiState] and empty callbacks are used so that the
 * screen can be previewed without requiring a real [ProfileViewModel].
 */
@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
fun ProfileSetupScreen3SmallPreview() {

    ProfileSetupScreen3(
        uiState = ProfileUiState(),
        onCultureChange = {},
        onRelaxChange = {},
        onAdventureChange = {},
        onSurpriseChange = {},
        onNightlifeChange = {},
        onBack = {},
        onFinish = {}
    )
}


/**
 * Preview of [ProfileSetupScreen3] using a larger Android screen size.
 *
 * This preview helps verify the layout and spacing of the final profile
 * setup step on a taller and wider Android device.
 */
@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 915
)
@Composable
fun ProfileSetupScreen3LargePreview() {

    ProfileSetupScreen3(
        uiState = ProfileUiState(),
        onCultureChange = {},
        onRelaxChange = {},
        onAdventureChange = {},
        onSurpriseChange = {},
        onNightlifeChange = {},
        onBack = {},
        onFinish = {}
    )
}