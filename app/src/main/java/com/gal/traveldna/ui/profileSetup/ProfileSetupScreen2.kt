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
 * Displays the second step of the TravelDNA profile setup questionnaire.
 *
 * This screen collects additional travel preferences from the user,
 * including museums, bars, photography, viewpoints, and shopping.
 *
 * Each preference is represented by a score from 1 to 5 using selectable
 * filter chips. The currently selected values are read from [uiState],
 * while changes are reported to the parent route through callback functions.
 *
 * The screen does not directly interact with [ProfileViewModel].
 * Instead, it receives the current [ProfileUiState] together with callback
 * functions for updating each preference.
 *
 * The user can navigate back to the first profile setup step using [onBack],
 * or continue to the third step using [onNext].
 *
 * The layout direction is explicitly set to left-to-right so that the
 * questionnaire keeps its English layout even when the Android device
 * is configured to use a right-to-left language.
 *
 * @param uiState The current profile setup state containing the user's
 * selected preference values.
 * @param onMuseumsChange Callback invoked when the museums preference changes.
 * @param onBarsChange Callback invoked when the bars preference changes.
 * @param onPhotographyChange Callback invoked when the photography preference changes.
 * @param onViewPointsChange Callback invoked when the viewpoints preference changes.
 * @param onShoppingChange Callback invoked when the shopping preference changes.
 * @param onNext Callback invoked when the user presses the Next button
 * to continue to the third profile setup step.
 * @param onBack Callback invoked when the user presses the Back button
 * to return to the first profile setup step.
 */
@Composable
fun ProfileSetupScreen2(
    uiState: ProfileUiState,
    onMuseumsChange: (Int) -> Unit,
    onBarsChange: (Int) -> Unit,
    onPhotographyChange: (Int) -> Unit,
    onViewPointsChange: (Int) -> Unit,
    onShoppingChange: (Int) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit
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
                text = "Profile Setup 2/3",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )


            // Museums
            Text(
                text = "  Museums",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.museum == score,
                        onClick = {
                            onMuseumsChange(score)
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


            // Bars
            Text(
                text = "  Bars",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.bars == score,
                        onClick = {
                            onBarsChange(score)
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


            // Photography
            Text(
                text = "  Photography",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.photography == score,
                        onClick = {
                            onPhotographyChange(score)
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


            // Viewpoints
            Text(
                text = "  Viewpoints",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.viewpoints == score,
                        onClick = {
                            onViewPointsChange(score)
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


            // Shopping
            Text(
                text = "  Shopping",
                fontSize = 18.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                (1..5).forEach { score ->

                    FilterChip(
                        selected = uiState.shopping == score,
                        onClick = {
                            onShoppingChange(score)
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
                        onNext()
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
                        text = "Next",
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}


/**
 * Preview of [ProfileSetupScreen2] using a compact Android screen size.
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
fun ProfileSetupScreen2SmallPreview() {

    ProfileSetupScreen2(
        uiState = ProfileUiState(),
        onMuseumsChange = {},
        onBarsChange = {},
        onPhotographyChange = {},
        onViewPointsChange = {},
        onShoppingChange = {},
        onNext = {},
        onBack = {}
    )
}


/**
 * Preview of [ProfileSetupScreen2] using a larger Android screen size.
 *
 * This preview helps verify the layout of the second profile setup step
 * on a taller and wider Android device without running the application.
 */
@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 915
)
@Composable
fun ProfileSetupScreen2LargePreview() {

    ProfileSetupScreen2(
        uiState = ProfileUiState(),
        onMuseumsChange = {},
        onBarsChange = {},
        onPhotographyChange = {},
        onViewPointsChange = {},
        onShoppingChange = {},
        onNext = {},
        onBack = {}
    )
}