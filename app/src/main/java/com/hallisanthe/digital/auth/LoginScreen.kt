package com.hallisanthe.digital.auth

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.hallisanthe.digital.ui.theme.InputBorder
import com.hallisanthe.digital.ui.theme.PrimarySaffron

@Composable
fun LoginScreen(

    onNavigateToRegister: () -> Unit,

    onLoginSuccess: (String) -> Unit

) {

    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }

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
            text = "Login",
            fontSize = 32.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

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

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .height(52.dp),

            onClick = {

                auth.signInWithEmailAndPassword(
                    email,
                    password
                )

                    .addOnCompleteListener { task ->

                        if (task.isSuccessful) {

                            val userId =
                                auth.currentUser?.uid

                            if (userId != null) {

                                firestore.collection("users")
                                    .document(userId)
                                    .get()

                                    .addOnSuccessListener { document ->

                                        val role =
                                            document.getString("role")
                                                ?: "Buyer"

                                        Toast.makeText(
                                            context,
                                            "Login Success",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        onLoginSuccess(role)

                                    }

                            }

                        } else {

                            errorMessage =
                                "Invalid email or password"

                        }

                    }

            },

            colors = ButtonDefaults.buttonColors(
                containerColor = PrimarySaffron
            )
        ) {

            Text(
                text = "Login",
                color = Color.White
            )

        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                onNavigateToRegister()

            }
        ) {

            Text(
                text = "Create New Account"
            )

        }

    }

}