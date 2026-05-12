package com.hallisanthe.digital.artisan

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.hallisanthe.digital.buyer.Product
import com.hallisanthe.digital.ui.theme.PrimaryLight
import com.hallisanthe.digital.ui.theme.PrimarySaffron
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

@Composable
fun MyProductsScreen(

    onEditClick: (Product) -> Unit

) {

    val firestore = FirebaseFirestore.getInstance()

    val auth = FirebaseAuth.getInstance()

    val productList = remember {

        mutableStateListOf<Product>()

    }

    val isLoading = remember {

        mutableStateOf(true)

    }

    val productToDelete = remember {

        mutableStateOf<Product?>(null)

    }

    LaunchedEffect(Unit) {

        firestore.collection("products")
            .whereEqualTo(

                "sellerId",

                auth.currentUser?.uid

            )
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
            text = "My Products",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (productList.isEmpty()) {

            Text(
                text = "No Products Added Yet"
            )

        } else {

            LazyVerticalGrid(

                columns = GridCells.Fixed(2),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                items(productList) { product ->

                    Card(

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

                            Image(
                                painter =
                                    rememberAsyncImagePainter(
                                        product.imageUri
                                    ),

                                contentDescription = null,

                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                                        .height(120.dp),

                                contentScale =
                                    ContentScale.Crop
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(12.dp)
                            )

                            Text(
                                text = product.name,
                                fontSize = 22.sp
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(4.dp)
                            )

                            Text(
                                text =
                                    "₹ ${product.price}"
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(16.dp)
                            )

                            Column(

                                verticalArrangement =
                                    Arrangement.spacedBy(
                                        8.dp
                                    )

                            ) {

                                Button(

                                    onClick = {

                                        onEditClick(
                                            product
                                        )

                                    },

                                    colors =
                                        ButtonDefaults
                                            .buttonColors(
                                                containerColor =
                                                    PrimarySaffron
                                            )

                                ) {

                                    Text(
                                        text = "Edit"
                                    )

                                }

                                Button(

                                    onClick = {

                                        productToDelete.value = product

                                    }

                                ) {

                                    Text(
                                        text = "Delete"
                                    )

                                }

                            }

                        }

                    }

                }

            }

        }

    }

    productToDelete.value?.let { product ->

        AlertDialog(

            onDismissRequest = {

                productToDelete.value = null

            },

            title = {

                Text(
                    text = "Delete Product"
                )

            },

            text = {

                Text(
                    text =
                        "Are you sure you want to delete this product?"
                )

            },

            confirmButton = {

                TextButton(

                    onClick = {

                        firestore
                            .collection("products")
                            .document(product.id)
                            .delete()

                        productList.remove(product)

                        productToDelete.value = null

                    }

                ) {

                    Text(
                        text = "Delete"
                    )

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {

                        productToDelete.value = null

                    }

                ) {

                    Text(
                        text = "Cancel"
                    )

                }

            }

        )

    }

}