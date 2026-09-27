package com.gal.traveldna.ui.profileSetup

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gal.traveldna.model.Difficulty

@Composable
fun ProfileSetupScreen(
    profileViewModel: ProfileViewModel = viewModel()
) {

    val uiState by profileViewModel.uiState.collectAsState()


    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Ltr
    ) {

        Column {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text="Please fill your travel preferences:" ,
                fontSize = 20.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )
            Spacer(modifier = Modifier.height(10.dp))


            Text(
                text = "  Nature",
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..5).forEach { score ->
                    FilterChip(
                        selected = uiState.nature == score,
                        onClick = {     profileViewModel.updateNature(score)
                        },
                        label = { Text(score.toString()) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "  Hiking",
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..5).forEach { score ->
                    FilterChip(
                        selected = uiState.hiking == score,
                        onClick = { profileViewModel.updateHiking(score) },
                        label = { Text(score.toString()) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "  Water",
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..5).forEach { score ->
                    FilterChip(
                        selected = uiState.water==score,
                        onClick = { profileViewModel.updateWater(score) },
                        label = { Text(score.toString()) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "  Food",
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..5).forEach { score ->
                    FilterChip(
                        selected = uiState.food==score,
                        onClick = { profileViewModel.updateFood(score) },
                        label = { Text(score.toString()) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "  History",
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..5).forEach { score ->
                    FilterChip(
                        selected = uiState.history==score,
                        onClick = { profileViewModel.updateHistory(score) },
                        label = { Text(score.toString()) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "  Relax",
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..5).forEach { score ->
                    FilterChip(
                        selected = uiState.relax==score,
                        onClick = { profileViewModel.updateRelax(score) },
                        label = { Text(score.toString()) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "  Adventure",
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                (1..5).forEach { score ->
                    FilterChip(
                        selected = uiState.adventure==score,
                        onClick = { profileViewModel.updateAdventure(score) },
                        label = { Text(score.toString()) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))


            Text(
                text = "  Preferred Difficulty",
                fontSize = 15.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Left
            )

            Spacer(modifier = Modifier.height(8.dp))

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
                            profileViewModel.updateDifficulty(difficulty)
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

            Spacer(modifier = Modifier.height(10.dp))


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Button(
                    onClick = {
                        // next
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

                Button(
                    onClick = {
                        // finish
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

@Preview(
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
fun HomeScreenSmallPreview() {
    ProfileSetupScreen()
}

@Preview(
    showBackground = true,
    widthDp = 412,
    heightDp = 915
)
@Composable
fun HomeScreenLargePreview() {
    ProfileSetupScreen()
}

