package com.hallisanthe.digital.profile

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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
fun ProfileScreen() {

    val firestore = FirebaseFirestore.getInstance()

    val auth = FirebaseAuth.getInstance()

    val context = LocalContext.current

    val fullName = remember {

        mutableStateOf("")

    }

    val phone = remember {

        mutableStateOf("")

    }

    val location = remember {

        mutableStateOf("")

    }

    val email = remember {

        mutableStateOf("")

    }

    val role = remember {

        mutableStateOf("")

    }

    val isLoading = remember {

        mutableStateOf(true)

    }

    LaunchedEffect(Unit) {

        firestore.collection("users")
            .document(
                auth.currentUser?.uid ?: ""
            )
            .get()

            .addOnSuccessListener { document ->

                fullName.value =
                    document.getString("name")
                        ?: ""

                phone.value =
                    document.getString("phone")
                        ?: ""

                location.value =
                    document.getString("location")
                        ?: ""

                email.value =
                    document.getString("email")
                        ?: ""

                role.value =
                    document.getString("role")
                        ?: ""

                isLoading.value = false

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
                .padding(16.dp),

            verticalArrangement =
                Arrangement.Center
        ) {

            Text(
                text = "My Profile",
                fontSize = 30.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(

                modifier = Modifier.fillMaxWidth(),

                value = fullName.value,

                onValueChange = {

                    fullName.value = it

                },

                label = {

                    Text(
                        text = "Full Name"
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

                value = phone.value,

                onValueChange = {

                    phone.value = it

                },

                label = {

                    Text(
                        text = "Phone Number"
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

                value = location.value,

                onValueChange = {

                    location.value = it

                },

                label = {

                    Text(
                        text = "Location URL"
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

                value = email.value,

                onValueChange = {

                },

                enabled = false,

                label = {

                    Text(
                        text = "Email"
                    )

                }

            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(

                modifier = Modifier.fillMaxWidth(),

                value = role.value,

                onValueChange = {

                },

                enabled = false,

                label = {

                    Text(
                        text = "Role"
                    )

                }

            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),

                onClick = {

                    val updatedData = hashMapOf(

                        "name" to
                                fullName.value,

                        "phone" to
                                phone.value,

                        "location" to
                                location.value

                    )

                    firestore.collection("users")
                        .document(
                            auth.currentUser?.uid
                                ?: ""
                        )
                        .update(
                            updatedData as Map<String, Any>
                        )

                        .addOnSuccessListener {

                            Toast.makeText(

                                context,

                                "Profile Updated",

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
                    text = "Save Changes"
                )

            }

        }

    }

}