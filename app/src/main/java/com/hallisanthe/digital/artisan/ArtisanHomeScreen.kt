package com.hallisanthe.digital.artisan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hallisanthe.digital.ui.theme.PrimarySaffron

@Composable
fun ArtisanHomeScreen(

    onNavigateToAddProduct: () -> Unit,

    onNavigateToMyProducts: () -> Unit,

    onProfileClick: () -> Unit,

    onLogoutClick: () -> Unit

) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Halli Santhe Seller Hub",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text =
                "Manage your local marketplace products"
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(

            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(56.dp),

            onClick = {

                onNavigateToAddProduct()

            },

            colors = ButtonDefaults.buttonColors(
                containerColor = PrimarySaffron
            )

        ) {

            Text(
                text = "Add New Product",
                color = Color.White
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(56.dp),

            onClick = {

                onNavigateToMyProducts()

            }

        ) {

            Text(
                text = "My Products"
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(56.dp),

            onClick = {

                onProfileClick()

            }

        ) {

            Text(
                text = "My Profile"
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(56.dp),

            onClick = {

                onLogoutClick()

            }

        ) {

            Text(
                text = "Logout"
            )

        }

    }

}