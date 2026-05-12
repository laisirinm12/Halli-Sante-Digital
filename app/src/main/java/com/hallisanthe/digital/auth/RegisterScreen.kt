package com.hallisanthe.digital.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hallisanthe.digital.ui.theme.InputBorder
import com.hallisanthe.digital.ui.theme.PrimarySaffron
import com.hallisanthe.digital.ui.theme.TextSecondary
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun RegisterScreen(

    onNavigateToLogin: () -> Unit,

    onLoginSuccess: (String) -> Unit

) {

    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }

    var fullName by remember {
        mutableStateOf("")
    }

    var phoneNumber by remember {
        mutableStateOf("")
    }

    var location by remember {
        mutableStateOf("")
    }

    var selectedRole by remember { mutableStateOf("Buyer") }

    var errorMessage by remember { mutableStateOf("") }

    val auth = FirebaseAuth.getInstance()

    val firestore = FirebaseFirestore.getInstance()

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Halli-Santhe Digital",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Connecting Artisans with Buyers",
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(0.85f),

            value = fullName,

            onValueChange = {
                fullName = it
            },

            label = {
                Text(text = "Full Name")
            },

            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimarySaffron,
                unfocusedBorderColor = InputBorder
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(0.85f),

            value = email,

            onValueChange = {
                email = it
            },

            label = {
                Text(text = "Email")
            },

            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimarySaffron,
                unfocusedBorderColor = InputBorder
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(0.85f),

            value = phoneNumber,

            onValueChange = {
                phoneNumber = it
            },

            label = {
                Text(text = "Phone Number")
            },

            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimarySaffron,
                unfocusedBorderColor = InputBorder
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(0.85f),

            value = password,

            onValueChange = {
                password = it
            },

            label = {
                Text(text = "Password")
            },

            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimarySaffron,
                unfocusedBorderColor = InputBorder
            )
        )

        if (errorMessage.isNotEmpty()) {

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = errorMessage,
                color = Color.Red
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(0.85f),

            value = location,

            onValueChange = {
                location = it
            },

            label = {
                Text(text = "Location")
            },

            textStyle = LocalTextStyle.current.copy(
                color = Color.Black
            ),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimarySaffron,
                unfocusedBorderColor = InputBorder
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Select Role",
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(0.85f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            RadioButton(
                selected = selectedRole == "Buyer",
                onClick = {
                    selectedRole = "Buyer"
                }
            )

            Text(text = "Buyer")

            Spacer(modifier = Modifier.width(24.dp))

            RadioButton(
                selected = selectedRole == "Artisan",
                onClick = {
                    selectedRole = "Artisan"
                }
            )

            Text(text = "Artisan")

        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(52.dp),

            onClick = {

                if (

                    fullName.isNotEmpty() &&

                    phoneNumber.isNotEmpty() &&

                    location.isNotEmpty() &&

                    email.isNotEmpty() &&

                    password.isNotEmpty()

                ) {

                    auth.createUserWithEmailAndPassword(
                        email,
                        password
                    )

                        .addOnCompleteListener { task ->

                            if (task.isSuccessful) {

                                val userId =
                                    auth.currentUser?.uid

                                val userData = hashMapOf(

                                    "name" to fullName,

                                    "phone" to phoneNumber,

                                    "location" to location,

                                    "email" to email,

                                    "role" to selectedRole

                                )

                                if (userId != null) {

                                    firestore.collection("users")
                                        .document(userId)
                                        .set(userData)

                                        .addOnSuccessListener {

                                            Toast.makeText(
                                                context,
                                                "Registration Success",
                                                Toast.LENGTH_SHORT
                                            ).show()

                                            onLoginSuccess(selectedRole)

                                        }

                                }

                            } else {

                                errorMessage =
                                    task.exception?.message
                                        ?: "Registration Failed"

                            }

                        }

                } else {

                    errorMessage =
                        "Please enter email and password"

                }

            },

            colors = ButtonDefaults.buttonColors(
                containerColor = PrimarySaffron
            )
        ) {

            Text(
                text = "Create Account",
                color = Color.White
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(

            onClick = {

                onNavigateToLogin()

            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent
            )

        ) {

            Text(
                text = "Already have an account? Login",
                color = PrimarySaffron
            )

        }

    }

}