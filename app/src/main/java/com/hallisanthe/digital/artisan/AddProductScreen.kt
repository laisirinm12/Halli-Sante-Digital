package com.hallisanthe.digital.artisan

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.hallisanthe.digital.ui.theme.InputBorder
import com.hallisanthe.digital.ui.theme.PrimarySaffron
import java.io.File
import java.io.FileOutputStream

@Composable
fun AddProductScreen() {

    var productName by remember {
        mutableStateOf("")
    }

    var productDescription by remember {
        mutableStateOf("")
    }

    var productPrice by remember {
        mutableStateOf("")
    }

    var capturedImageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    var compressedImageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    var errorMessage by remember {
        mutableStateOf("")
    }

    val firestore = FirebaseFirestore.getInstance()

    val auth = FirebaseAuth.getInstance()

    val context = LocalContext.current

    val imageFile = File(

        context.cacheDir,

        "product_${System.currentTimeMillis()}.jpg"

    )

    val imageUri = FileProvider.getUriForFile(

        context,

        "${context.packageName}.provider",

        imageFile

    )

    val cameraLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.TakePicture()

        ) { success ->

            if (success) {

                capturedImageUri = imageUri

            }

        }

    val permissionLauncher =
        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts.RequestPermission()

        ) { granted ->

            if (granted) {

                cameraLauncher.launch(imageUri)

            }

        }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(
                rememberScrollState()
            )
            .padding(16.dp),

        verticalArrangement =
            Arrangement.Center,

        horizontalAlignment =
            Alignment.CenterHorizontally

    ) {

        Text(
            text = "Add Product",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(

            onClick = {

                if (

                    ContextCompat.checkSelfPermission(

                        context,

                        Manifest.permission.CAMERA

                    ) == PackageManager.PERMISSION_GRANTED

                ) {

                    cameraLauncher.launch(imageUri)

                } else {

                    permissionLauncher.launch(

                        Manifest.permission.CAMERA

                    )

                }

            },

            colors = ButtonDefaults.buttonColors(
                containerColor = PrimarySaffron
            )

        ) {

            Text(
                text = "Capture Product Image",
                color = Color.White
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        capturedImageUri?.let {

            val inputStream =

                context.contentResolver
                    .openInputStream(it)

            val bitmap = BitmapFactory
                .decodeStream(inputStream)

            val compressedFile = File(

                context.cacheDir,

                "compressed_${System.currentTimeMillis()}.jpg"

            )

            val outputStream = FileOutputStream(
                compressedFile
            )

            bitmap.compress(

                Bitmap.CompressFormat.JPEG,

                40,

                outputStream

            )

            outputStream.flush()

            outputStream.close()

            compressedImageUri = Uri.fromFile(
                compressedFile
            )

            Image(

                painter =
                    rememberAsyncImagePainter(it),

                contentDescription = null,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),

                contentScale =
                    ContentScale.Crop

            )

            Spacer(modifier = Modifier.height(16.dp))

        }

        OutlinedTextField(

            modifier = Modifier.fillMaxWidth(),

            value = productName,

            onValueChange = {

                productName = it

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

            value = productDescription,

            onValueChange = {

                productDescription = it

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

            value = productPrice,

            onValueChange = {

                productPrice = it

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

        if (errorMessage.isNotEmpty()) {

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = errorMessage,
                color = Color.Red
            )

        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(

            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),

            onClick = {

                if (

                    productName.isNotEmpty() &&

                    productDescription.isNotEmpty() &&

                    productPrice.isNotEmpty() &&

                    compressedImageUri != null

                ) {

                    val productData = hashMapOf(

                        "name" to productName,

                        "description" to productDescription,

                        "price" to productPrice,

                        "imageUri" to
                                compressedImageUri.toString(),

                        "sellerId" to
                                auth.currentUser?.uid

                    )

                    firestore.collection("products")
                        .add(productData)

                        .addOnSuccessListener {

                            Toast.makeText(

                                context,

                                "Product Added",

                                Toast.LENGTH_SHORT

                            ).show()

                            productName = ""
                            productDescription = ""
                            productPrice = ""
                            capturedImageUri = null
                            compressedImageUri = null

                        }

                } else {

                    errorMessage =

                        "Fill all fields and capture image"

                }

            },

            colors =
                ButtonDefaults.buttonColors(
                    containerColor =
                        PrimarySaffron
                )

        ) {

            Text(
                text = "Upload Product",
                color = Color.White
            )

        }

    }

}