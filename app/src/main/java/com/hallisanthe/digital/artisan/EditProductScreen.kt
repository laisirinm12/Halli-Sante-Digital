package com.hallisanthe.digital.artisan

import android.widget.Toast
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
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore
import com.hallisanthe.digital.buyer.Product
import com.hallisanthe.digital.ui.theme.InputBorder
import com.hallisanthe.digital.ui.theme.PrimarySaffron

@Composable
fun EditProductScreen(

    product: Product

) {

    val firestore = FirebaseFirestore.getInstance()

    val context = LocalContext.current

    val productName = remember {

        mutableStateOf(product.name)

    }

    val productDescription = remember {

        mutableStateOf(product.description)

    }

    val productPrice = remember {

        mutableStateOf(product.price)

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(
                rememberScrollState()
            )
            .padding(16.dp),

        verticalArrangement =
            Arrangement.Center
    ) {

        Text(
            text = "Edit Product",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(

            modifier = Modifier.fillMaxWidth(),

            value = productName.value,

            onValueChange = {

                productName.value = it

            },

            label = {

                Text(
                    text = "Product Name"
                )

            },

            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),

            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor =
                        PrimarySaffron,

                    unfocusedBorderColor =
                        InputBorder
                )

        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            modifier = Modifier.fillMaxWidth(),

            value = productDescription.value,

            onValueChange = {

                productDescription.value = it

            },

            label = {

                Text(
                    text = "Description"
                )

            },

            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),

            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor =
                        PrimarySaffron,

                    unfocusedBorderColor =
                        InputBorder
                )

        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(

            modifier = Modifier.fillMaxWidth(),

            value = productPrice.value,

            onValueChange = {

                productPrice.value = it

            },

            label = {

                Text(
                    text = "Price"
                )

            },

            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),

            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor =
                        PrimarySaffron,

                    unfocusedBorderColor =
                        InputBorder
                )

        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(

            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),

            onClick = {

                val updatedProduct = hashMapOf(

                    "name" to
                            productName.value,

                    "description" to
                            productDescription.value,

                    "price" to
                            productPrice.value

                )

                firestore.collection("products")
                    .document(product.id)
                    .update(updatedProduct as Map<String, Any>)

                    .addOnSuccessListener {

                        Toast.makeText(

                            context,

                            "Product Updated",

                            Toast.LENGTH_SHORT

                        ).show()

                    }

            },

            colors =
                ButtonDefaults.buttonColors(
                    containerColor =
                        PrimarySaffron
                )

        ) {

            Text(
                text = "Update Product"
            )

        }

    }

}