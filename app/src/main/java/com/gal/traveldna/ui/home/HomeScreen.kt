package com.gal.traveldna.ui.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gal.traveldna.ui.home.HomeScreen

@Preview
@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.Yellow),

    ){
        Column(
            modifier = Modifier.weight(0.5f).fillMaxWidth().padding(60.dp),
            verticalArrangement = Arrangement.Top,
            )
            {
            Text(
                text="TravelDNA",
                fontSize = 30.sp
            )
            Spacer(
                Modifier.height(60.dp)
            )
            Text(
                text="Find a trip that fits you",
                fontSize=18.sp
            )
            Spacer(
                Modifier.height(30.dp)
            )
            Text(
                text="How do you feel today?",
                fontSize=18.sp
            )

        }
        Column(
            modifier = Modifier.weight(0.77f).fillMaxWidth().padding(60.dp),


            ){
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text="\uD83C\uDF0A Water",
                    fontSize = 18.sp,
                    modifier = Modifier.weight(1f)
                )
                Spacer(
                    Modifier.width(40.dp)
                )
                Text(
                    text="❤\uFE0F Date",
                    fontSize=18.sp,
                    modifier = Modifier.weight(1f)
                )

            }

            Spacer(
                Modifier.height(20.dp)
            )



            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text="\uD83E\uDD7E Adventure",
                    fontSize=18.sp,
                    modifier = Modifier.weight(1f)
                )
                Spacer(
                    Modifier.width(40.dp)
                )
                Text(
                    text="\uD83D\uDE34 Relax",
                    fontSize=18.sp,
                    modifier = Modifier.weight(1f)
                )

            }

            Spacer(
                Modifier.height(20.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text="\uD83C\uDF77 Food",
                    fontSize=18.sp,
                    modifier = Modifier.weight(1f)
                )
                Spacer(
                    Modifier.width(40.dp)
                )
                Text(
                    text="\uD83C\uDFB2 Surprise",
                    fontSize=18.sp,
                    modifier = Modifier.weight(1f)
                )

            }



            Spacer(
                Modifier.height(20.dp)
            )

            Button(
                onClick = {
                    // בהמשך נעבור למסך ההמלצות
                },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
            ) {
                Text("Explore")
            }





        }







    }
}