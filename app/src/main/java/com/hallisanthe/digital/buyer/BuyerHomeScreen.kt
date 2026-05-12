package com.hallisanthe.digital.buyer

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.firestore.FirebaseFirestore
import com.hallisanthe.digital.ui.theme.PrimaryLight
import androidx.compose.foundation.clickable
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.Alignment
import androidx.compose.material3.Button

@Composable
fun BuyerHomeScreen(

    onProductClick: (Product) -> Unit,
    onProfileClick: () -> Unit,
    onLogoutClick: () -> Unit

) {

    val firestore = FirebaseFirestore.getInstance()

    val productList = remember {

        mutableStateListOf<Product>()

    }

    var searchQuery = remember {

        androidx.compose.runtime.mutableStateOf("")

    }

    var isLoading = remember {

        androidx.compose.runtime.mutableStateOf(true)

    }

    LaunchedEffect(Unit) {

        firestore.collection("products")
            .get()

            .addOnSuccessListener { documents ->

                productList.clear()

                for (document in documents) {

                    val product = Product(

                        id = document.id,

                        name =
                            document.getString("name")
                                ?: "",

                        description =
                            document.getString("description")
                                ?: "",

                        price =
                            document.getString("price")
                                ?: "",

                        imageUri =
                            document.getString("imageUri")
                                ?: "",

                        sellerId =
                            document.getString("sellerId")
                                ?: ""

                    )

                    productList.add(product)

                }

                isLoading.value = false

            }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Halli Santhe Digital",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text =
                "Discover Local Artisan Products",
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(

            onClick = {

                onProfileClick()

            }

        ) {

            Text(
                text = "My Profile"
            )

        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(

            onClick = {

                onLogoutClick()

            }

        ) {

            Text(
                text = "Logout"
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            modifier = Modifier.fillMaxWidth(),

            value = searchQuery.value,

            onValueChange = {

                searchQuery.value = it

            },

            label = {

                Text(
                    text = "Search Products"
                )

            }

        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Featured Products",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Spacer(modifier = Modifier.height(16.dp))

        val filteredProducts =

            productList.filter {

                it.name.contains(

                    searchQuery.value,

                    ignoreCase = true

                )

            }

        when {

            isLoading.value -> {

                CircularProgressIndicator()

            }

            filteredProducts.isEmpty() -> {

                Column(

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 40.dp),

                    horizontalAlignment =
                        Alignment.CenterHorizontally

                ) {

                    Text(
                        text = "No Products Found",
                        fontSize = 24.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(8.dp)
                    )

                    Text(
                        text =
                            "Try searching something else"
                    )

                }

            }

            else -> {

                LazyVerticalGrid(

                    columns = GridCells.Fixed(2),

                    verticalArrangement =
                        Arrangement.spacedBy(12.dp),

                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)

                ) {

                    items(filteredProducts) { product ->

                        Card(

                            modifier = Modifier.clickable {

                                onProductClick(product)

                            },

                            colors =
                                CardDefaults.cardColors(
                                    containerColor =
                                        PrimaryLight
                                )

                        ) {

                            Column(
                                modifier =
                                    Modifier.padding(12.dp)
                            ) {

                                if (
                                    product.imageUri.isNotEmpty()
                                ) {

                                    Image(
                                        painter =
                                            rememberAsyncImagePainter(
                                                product.imageUri
                                            ),

                                        contentDescription = null,

                                        modifier =
                                            Modifier
                                                .fillMaxWidth()
                                                .height(140.dp),

                                        contentScale =
                                            ContentScale.Crop
                                    )

                                    Spacer(
                                        modifier =
                                            Modifier.height(8.dp)
                                    )

                                }

                                Text(
                                    text = product.name,
                                    fontSize = 18.sp
                                )

                                Spacer(
                                    modifier =
                                        Modifier.height(4.dp)
                                )

                                Text(
                                    text = product.price
                                )

                            }

                        }

                    }

                }

            }

        }

    }

}