package com.gal.traveldna.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gal.traveldna.model.Difficulty
import com.gal.traveldna.model.TripStyle



/**
 * Displays the main home screen of the TravelDNA application.
 *
 * This screen allows the user to describe the type of trip they currently
 * want to create. It displays several selectable trip styles, such as water,
 * adventure, relaxation, food and wine, culture, and surprise.
 *
 * Multiple trip styles can be selected at the same time. The currently
 * selected styles are read from [uiState], while changes are reported through
 * [onStyleChange].
 *
 * The screen also allows the user to choose a requested trip difficulty.
 * The selected difficulty is read from [uiState] and changes are reported
 * through [onDifficultyChange].
 *
 * Additional callbacks are provided for destination, duration, travelers,
 * and budget so that these inputs can be connected to the same
 * [HomeUiState] as the screen is expanded.
 *
 * The layout direction is explicitly set to left-to-right so that the
 * application keeps its English layout even when the Android device is
 * configured to use a right-to-left language.
 *
 * @param uiState The current state of the home screen, containing the user's
 * current trip preferences and selections.
 * @param onStyleChange Callback invoked when the user selects or deselects
 * a [TripStyle].
 * @param onDifficultyChange Callback invoked when the requested
 * [Difficulty] changes.
 * @param onDestinationChange Callback invoked when the trip destination changes.
 * @param onDurationChange Callback invoked when the requested trip duration changes.
 * @param onTravelerChange Callback invoked when a traveler is added to the trip.
 * @param onBudgetChange Callback invoked when the trip budget changes.
 * @param onExplore Callback invoked when the user presses the Explore button.
 */
@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onStyleChange: (TripStyle) -> Unit,
    onDifficultyChange: (Difficulty?) -> Unit,
    onDestinationChange: (String) -> Unit,
    onDurationChange: (Int) -> Unit,
    onTravelerChange: (String) -> Unit,
    onBudgetChange:(Int?) ->Unit,

    onExplore: () -> Unit) {





    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Ltr
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Yellow)
                .safeDrawingPadding(),
            contentAlignment = Alignment.TopCenter
        ) {

            Column(
                modifier = Modifier
                    .widthIn(max = 420.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(
                        horizontal = 24.dp,
                        vertical = 24.dp
                    ),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalAlignment = Alignment.Start
            ) {

                Text(
                    text = "TravelDNA",
                    fontSize = 30.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Left
                )

                Text(
                    text = "Find a trip that fits you",
                    fontSize = 18.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Left
                )

                Text(
                    text = "What kind of trip do you want today?",
                    fontSize = 18.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Left
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    TripStyleChip(
                        text = "💧 Water",
                        isSelected = TripStyle.WATER in uiState.selectedStyles,
                        onClick = {
                            onStyleChange(TripStyle.WATER)
                        },
                        modifier = Modifier.weight(1f)
                    )

                    TripStyleChip(
                        text = "🥾 Adventure",
                        isSelected = TripStyle.ADVENTURE in uiState.selectedStyles,
                        onClick = {
                            onStyleChange(TripStyle.ADVENTURE)
                        }

                        ,
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    TripStyleChip(
                        text = "😴 Relax",
                        isSelected = TripStyle.RELAX in uiState.selectedStyles,
                        onClick = {
                            onStyleChange(TripStyle.RELAX)
                        },
                        modifier = Modifier.weight(1f)
                    )

                    TripStyleChip(
                        text = "🍷 Food & Wine",
                        isSelected = TripStyle.FOOD_WINE in uiState.selectedStyles,
                        onClick = {
                            onStyleChange(TripStyle.FOOD_WINE)
                        },
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    TripStyleChip(
                        text = "\uD83C\uDFDB Culture",
                        isSelected = TripStyle.CULTURE in uiState.selectedStyles,
                        onClick = {
                            onStyleChange(TripStyle.CULTURE)
                        },
                        modifier = Modifier.weight(1f)
                    )
                    TripStyleChip(
                        text = "\uD83C\uDFB2 Surprise",
                        isSelected = TripStyle.SURPRISE in uiState.selectedStyles,
                        onClick = {
                            onStyleChange(TripStyle.SURPRISE)
                        },
                        modifier = Modifier.weight(1f)
                    )


                }
                Text(
                    text = "Difficulty:",
                    fontSize = 18.sp
                )
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {


                    SegmentedButton(

                        selected = uiState.requestedDifficulty == Difficulty.EASY,
                        onClick = {
                            onDifficultyChange(Difficulty.EASY)
                        },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = 0,
                            count = 3
                        )
                    ) {
                        Text("Easy")
                    }

                    SegmentedButton(
                        selected = uiState.requestedDifficulty == Difficulty.MEDIUM,
                        onClick = {
                            onDifficultyChange(Difficulty.MEDIUM)
                        },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = 1,
                            count = 3
                        )
                    ) {
                        Text("Medium")
                    }

                    SegmentedButton(
                        selected = uiState.requestedDifficulty == Difficulty.HARD,
                        onClick = {
                            onDifficultyChange(Difficulty.HARD)
                        },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = 2,
                            count = 3
                        )
                    ) {
                        Text("Hard")
                    }
                }


                Button(
                    onClick = {
                        onExplore()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Explore",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }

                Text(
                    text = "Selected: ${uiState.selectedStyles}",
                    fontSize = 14.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Left
                )
            }
        }
    }
}


/**
 * Displays a reusable selectable chip representing a single trip style.
 *
 * The component does not manage its own state. Instead, its selected state
 * is supplied through [isSelected], and click events are reported through
 * [onClick]. This allows the parent screen and ViewModel to remain responsible
 * for managing the actual trip-style selection state.
 *
 * @param text The text displayed inside the chip.
 * @param isSelected Indicates whether the trip style is currently selected.
 * @param onClick Callback invoked when the user presses the chip.
 * @param modifier Optional [Modifier] used to control the layout and appearance
 * of the chip.
 */
@Composable
fun TripStyleChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = {
            Text(
                text = text,
                maxLines = 1,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )
        },
        modifier = modifier
            .height(48.dp)
    )
}


/**
 * Preview of [HomeScreen] using a compact Android screen size.
 *
 * A default [HomeUiState] and empty callbacks are supplied so that the
 * screen can be previewed without creating a [HomeViewModel].
 */
@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
fun HomeScreenSmallPreview() {
    HomeScreen(
        uiState = HomeUiState(),
        onStyleChange = {},
        onDifficultyChange = {},
        onDestinationChange = {},
        onDurationChange = {},
        onTravelerChange = {},
        onBudgetChange = {},
        onExplore = {}
    )
}


/**
 * Preview of [HomeScreen] using a larger Android screen size.
 *
 * This preview is used to check how the home screen layout behaves on a
 * taller and wider device without requiring the application to be run.
 */
@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 915
)
@Composable
fun HomeScreenLargePreview() {
    HomeScreen(
        uiState = HomeUiState(),
        onStyleChange = {},
        onDifficultyChange = {},
        onDestinationChange = {},
        onDurationChange = {},
        onTravelerChange = {},
        onBudgetChange = {},
        onExplore = {}
    )
}