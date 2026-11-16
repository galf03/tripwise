package com.gal.traveldna.ui.tripPlanning

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gal.traveldna.model.TripGenerationState


@Composable
fun TripPlanningScreen(
    uiState: TripGenerationState,
    onRetry: () -> Unit
) {

    when (uiState) {

        TripGenerationState.Idle -> {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Ready to build your trip",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
            }
        }


        TripGenerationState.Loading -> {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                CircularProgressIndicator()

                Text(
                    text = "Building your trip...",
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }


        is TripGenerationState.Success -> {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "Your Trip",
                    fontSize = 26.sp
                )

                Text(
                    text = "Destination: ${uiState.trip.destination}",
                    fontSize = 18.sp
                )

                Text(
                    text = "Duration: ${uiState.trip.durationMinutes} minutes"
                )

                Text(
                    text = "Estimated cost: ${uiState.trip.estimatedCost}"
                )

                uiState.trip.stops.forEachIndexed { index, stop ->

                    Text(
                        text =
                            "${index + 1}. ${stop.attraction.name}\n" +
                                    "Start: ${stop.startTime}\n" +
                                    "End: ${stop.endTime}\n" +
                                    "Duration: ${stop.durationInMinutes} minutes\n" +
                                    "Cost: ${stop.cost}",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }


        is TripGenerationState.Error -> {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = uiState.message,
                    textAlign = TextAlign.Center
                )

                Button(
                    onClick = onRetry,
                    modifier = Modifier.padding(top = 16.dp)
                ) {

                    Text("Retry")
                }
            }
        }
    }
}