
package com.gal.traveldna.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gal.traveldna.model.Difficulty
import com.gal.traveldna.model.Duration
import com.gal.traveldna.model.TripStyle
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.InputChip
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onStyleChange: (TripStyle) -> Unit,
    onDifficultyChange: (Difficulty?) -> Unit,
    onDestinationChange: (String) -> Unit,
    onDurationChange: (Duration) -> Unit,
    onAddTraveler: (String) -> Unit,
    onBudgetChange: (Int?) -> Unit,
    onExplore: () -> Unit,
    onRemoveTraveler: (String) -> Unit
) {

    var travelerName by rememberSaveable {
        mutableStateOf("")
    }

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
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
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
                    fontSize = 18.sp
                )

                Text(
                    text = "What kind of trip do you want today?",
                    fontSize = 18.sp
                )

                // Destination and budget
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = uiState.destination,
                        onValueChange = onDestinationChange,
                        label = { Text("Destination") },
                        singleLine = true,
                        modifier = Modifier.weight(2f)
                    )

                    OutlinedTextField(
                        value = uiState.budget?.toString() ?: "",
                        onValueChange = { newText ->
                            if (newText.isEmpty() ||
                                newText.all { it.isDigit() }
                            ) {
                                val budget = newText.toIntOrNull()
                                if (newText.isEmpty() || budget != null) {
                                    onBudgetChange(budget)
                                }
                            }
                        },
                        label = { Text("Budget") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }

                // Duration
                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val durations = listOf(
                        Duration.TWO_HOUR to "2h",
                        Duration.FOUR_HOUR to "4h",
                        Duration.SIX_HOUR to "6h",
                        Duration.FULL_DAY to "Full Day"
                    )

                    durations.forEachIndexed { index, pair ->
                        SegmentedButton(
                            selected = uiState.duration == pair.first,
                            onClick = {
                                onDurationChange(pair.first)
                            },
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = durations.size
                            )
                        ) {
                            Text(pair.second)
                        }
                    }
                }

                // Trip styles
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TripStyleChip(
                            text = "💧 Water",
                            isSelected = TripStyle.WATER in uiState.selectedStyles,
                            onClick = { onStyleChange(TripStyle.WATER) },
                            modifier = Modifier.weight(1f)
                        )

                        TripStyleChip(
                            text = "🥾 Adventure",
                            isSelected = TripStyle.ADVENTURE in uiState.selectedStyles,
                            onClick = { onStyleChange(TripStyle.ADVENTURE) },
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
                            onClick = { onStyleChange(TripStyle.RELAX) },
                            modifier = Modifier.weight(1f)
                        )

                        TripStyleChip(
                            text = "🍷 Food & Wine",
                            isSelected = TripStyle.FOOD_WINE in uiState.selectedStyles,
                            onClick = { onStyleChange(TripStyle.FOOD_WINE) },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TripStyleChip(
                            text = "🏛 Culture",
                            isSelected = TripStyle.CULTURE in uiState.selectedStyles,
                            onClick = { onStyleChange(TripStyle.CULTURE) },
                            modifier = Modifier.weight(1f)
                        )

                        TripStyleChip(
                            text = "🎲 Surprise",
                            isSelected = TripStyle.SURPRISE in uiState.selectedStyles,
                            onClick = { onStyleChange(TripStyle.SURPRISE) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Difficulty
                Text(
                    text = "Difficulty:",
                    fontSize = 18.sp
                )

                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    val difficulties = listOf(
                        Difficulty.EASY to "Easy",
                        Difficulty.MEDIUM to "Medium",
                        Difficulty.HARD to "Hard"
                    )

                    difficulties.forEachIndexed { index, pair ->
                        SegmentedButton(
                            selected = uiState.requestedDifficulty == pair.first,
                            onClick = {
                                onDifficultyChange(pair.first)
                            },
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = difficulties.size
                            )
                        ) {
                            Text(pair.second)
                        }
                    }
                }



// Travelers - input and add button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = travelerName,
                        onValueChange = { travelerName = it },
                        label = { Text("Traveler name") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )

                    Button(
                        onClick = {
                            onAddTraveler(travelerName.trim())
                            travelerName = ""
                        },
                        enabled = travelerName.isNotBlank()
                    ) {
                        Text("Add")
                    }
                }

// Travelers - horizontal list
                if (uiState.travelers.isNotEmpty()) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(
                            items = uiState.travelers,
                            key = { traveler -> traveler.id }
                        ) { traveler ->
                            InputChip(
                                selected = false,
                                onClick = {
                                    onRemoveTraveler(traveler.id)
                                },
                                label = {
                                    Text(
                                        text = if (traveler.nickname.isBlank()) {
                                            traveler.name
                                        } else {
                                            "${traveler.name} (${traveler.nickname})"
                                        },
                                        maxLines = 1
                                    )
                                },
                                trailingIcon = {
                                    Text("✕")
                                }
                            )
                        }
                    }
                }


                // Explore
                Button(
                    onClick = onExplore,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = uiState.canExplore
                ) {
                    Text(
                        text = "Explore",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }

                // Temporary debug display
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
        modifier = modifier.height(48.dp)
    )
}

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
        onAddTraveler = {},
        onBudgetChange = {},
        onExplore = {},
        onRemoveTraveler = {}
    )
}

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
        onAddTraveler = {},
        onBudgetChange = {},
        onExplore = {},
        onRemoveTraveler = {}
    )
}
