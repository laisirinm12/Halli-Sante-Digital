package com.hallisanthe.digital.buyer

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.firestore.FirebaseFirestore
import com.hallisanthe.digital.ui.theme.PrimaryLight
import com.hallisanthe.digital.ui.theme.PrimarySaffron
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable


@Composable
fun ProductDetailScreen(

    productId: String,

    onImageClick: (String) -> Unit

) {

    val firestore = FirebaseFirestore.getInstance()

    val product = remember {

        mutableStateOf<Product?>(null)

    }

    val sellerName = remember {
        mutableStateOf("")
    }

    val sellerPhone = remember {
        mutableStateOf("")
    }

    val sellerLocation = remember {
        mutableStateOf("")
    }

    val isLoading = remember {
        mutableStateOf(true)
    }

    val context = LocalContext.current

    LaunchedEffect(Unit) {

        firestore.collection("products")
            .document(productId)
            .get()

            .addOnSuccessListener { productDocument ->

                val fetchedProduct = Product(

                    id = productDocument.id,

                    name =
                        productDocument.getString("name")
                            ?: "",

                    description =
                        productDocument.getString("description")
                            ?: "",

                    price =
                        productDocument.getString("price")
                            ?: "",

                    imageUri =
                        productDocument.getString("imageUri")
                            ?: "",

                    sellerId =
                        productDocument.getString("sellerId")
                            ?: ""

                )

                product.value = fetchedProduct

                firestore.collection("users")
                    .document(
                        fetchedProduct.sellerId
                    )
                    .get()

                    .addOnSuccessListener { document ->

                        sellerName.value =
                            document.getString("name")
                                ?: ""

                        sellerPhone.value =
                            document.getString("phone")
                                ?: ""

                        sellerLocation.value =
                            document.getString("location")
                                ?: ""

                        isLoading.value = false

                    }

            }

    }

    if (isLoading.value) {

        Column(
            modifier = Modifier.fillMaxSize(),

            verticalArrangement =
                Arrangement.Center
        ) {

            CircularProgressIndicator()

        }

    } else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(16.dp)
        ) {

            Image(
                painter =
                    rememberAsyncImagePainter(
                        product.value?.imageUri
                    ),

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clickable {

                        onImageClick(

                            product.value?.imageUri ?: ""

                        )

                    },

                contentScale =
                    ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = product.value?.name ?: "",
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "₹ ${product.value?.price ?: ""}",
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = product.value?.description ?: ""
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(

                colors =
                    CardDefaults.cardColors(
                        containerColor =
                            PrimaryLight
                    )

            ) {

                Column(
                    modifier =
                        Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Seller Details",
                        fontSize = 22.sp
                    )

                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )

                    Text(
                        text =
                            "Name: ${sellerName.value}"
                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    Text(
                        text =
                            "Phone: ${sellerPhone.value}"
                    )

                    Spacer(
                        modifier =
                            Modifier.height(6.dp)
                    )

                    Text(

                        text =
                            "Location: Open In Maps",

                        modifier = Modifier.clickable {

                            val intent = Intent(

                                Intent.ACTION_VIEW,

                                Uri.parse(
                                    sellerLocation.value
                                )

                            )

                            context.startActivity(intent)

                        }

                    )

                }

            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),

                onClick = {

                    val message =

                        "Hello ${sellerName.value}, " +
                                "I am interested in " +
                                "${product.value?.name ?: ""}"

                    val intent = Intent(

                        Intent.ACTION_VIEW,

                        Uri.parse(

                            "https://wa.me/" +

                                    sellerPhone.value +

                                    "?text=" +

                                    Uri.encode(message)

                        )

                    )

                    context.startActivity(intent)

                },

                colors = ButtonDefaults.buttonColors(
                    containerColor =
                        PrimarySaffron
                )

            ) {

                Text(
                    text = "Send Message",
                    fontSize = 18.sp
                )

            }

        }

    }

}