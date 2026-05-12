package com.hallisanthe.digital.buyer

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import androidx.compose.ui.unit.dp

@Composable
fun FullScreenImageScreen(

    imageUrl: String,

    onBackClick: () -> Unit

) {

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)

    ) {

        Image(

            painter =
                rememberAsyncImagePainter(
                    imageUrl
                ),

            contentDescription = null,

            modifier =
                Modifier.fillMaxSize(),

            contentScale =
                ContentScale.Fit

        )

        IconButton(

            onClick = {

                onBackClick()

            },

            modifier =
                Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)

        ) {

            Text(

                text = "←",

                color = Color.White,

                fontSize = 28.sp

            )

        }

    }

}