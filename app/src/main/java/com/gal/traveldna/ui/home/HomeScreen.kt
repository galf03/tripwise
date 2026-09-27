package com.gal.traveldna.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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


@Composable
fun HomeScreen() {

    var selectedStyles by remember {
        mutableStateOf(setOf<TripStyle>())
    }

    var difficulty by remember {
        mutableStateOf(Difficulty.MEDIUM)
    }

    fun toggleStyle(style: TripStyle) {
        selectedStyles =
            if (style in selectedStyles) {
                selectedStyles - style
            } else {
                selectedStyles + style
            }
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
                        isSelected = TripStyle.WATER in selectedStyles,
                        onClick = {
                            toggleStyle(TripStyle.WATER)
                        },
                        modifier = Modifier.weight(1f)
                    )

                    TripStyleChip(
                        text = "🥾 Adventure",
                        isSelected = TripStyle.ADVENTURE in selectedStyles,
                        onClick = {
                            toggleStyle(TripStyle.ADVENTURE)
                        },
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    TripStyleChip(
                        text = "😴 Relax",
                        isSelected = TripStyle.RELAX in selectedStyles,
                        onClick = {
                            toggleStyle(TripStyle.RELAX)
                        },
                        modifier = Modifier.weight(1f)
                    )

                    TripStyleChip(
                        text = "🍷 Food & Wine",
                        isSelected = TripStyle.FOOD_WINE in selectedStyles,
                        onClick = {
                            toggleStyle(TripStyle.FOOD_WINE)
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
                        isSelected = TripStyle.CULTURE in selectedStyles,
                        onClick = {
                            toggleStyle(TripStyle.CULTURE)
                        },
                        modifier = Modifier.weight(1f)
                    )
                    TripStyleChip(
                        text = "\uD83C\uDFB2 Surprise",
                        isSelected = TripStyle.SURPRISE in selectedStyles,
                        onClick = {
                            toggleStyle(TripStyle.SURPRISE)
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

                        selected = difficulty == Difficulty.EASY,
                        onClick = {
                            difficulty = Difficulty.EASY
                        },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = 0,
                            count = 3
                        )
                    ) {
                        Text("Easy")
                    }

                    SegmentedButton(
                        selected = difficulty == Difficulty.MEDIUM,
                        onClick = {
                            difficulty = Difficulty.MEDIUM
                        },
                        shape = SegmentedButtonDefaults.itemShape(
                            index = 1,
                            count = 3
                        )
                    ) {
                        Text("Medium")
                    }

                    SegmentedButton(
                        selected = difficulty == Difficulty.HARD,
                        onClick = {
                            difficulty = Difficulty.HARD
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
                        // בהמשך נעבור למסך בניית הטיול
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
                    text = "Selected: $selectedStyles",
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
        modifier = modifier
            .height(48.dp)
    )
}


@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
fun HomeScreenSmallPreview() {
    HomeScreen()
}


@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 915
)
@Composable
fun HomeScreenLargePreview() {
    HomeScreen()
}