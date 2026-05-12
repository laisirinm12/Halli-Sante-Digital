package com.hallisanthe.digital.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.hallisanthe.digital.artisan.AddProductScreen
import com.hallisanthe.digital.artisan.ArtisanHomeScreen
import com.hallisanthe.digital.auth.LoginScreen
import com.hallisanthe.digital.auth.RegisterScreen
import com.hallisanthe.digital.buyer.BuyerHomeScreen
import com.hallisanthe.digital.buyer.ProductDetailScreen
import com.hallisanthe.digital.artisan.MyProductsScreen
import com.hallisanthe.digital.artisan.EditProductScreen
import com.hallisanthe.digital.buyer.Product
import com.google.gson.Gson
import java.net.URLDecoder
import java.net.URLEncoder
import com.hallisanthe.digital.profile.ProfileScreen
import com.hallisanthe.digital.buyer.FullScreenImageScreen
import com.google.firebase.auth.FirebaseAuth
@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val auth = FirebaseAuth.getInstance()

    NavHost(
        navController = navController,
        startDestination =

            if (auth.currentUser != null)

                "role_check"

            else

                "login"
    )
    {

        composable("role_check") {

            val firestore =
                com.google.firebase.firestore
                    .FirebaseFirestore
                    .getInstance()

            firestore.collection("users")
                .document(

                    auth.currentUser?.uid
                        ?: ""

                )
                .get()

                .addOnSuccessListener { document ->

                    val role =

                        document.getString("role")
                            ?: ""

                    if (role == "Buyer") {

                        navController.navigate(
                            "buyer_home"
                        ) {

                            popUpTo(0)

                        }

                    } else {

                        navController.navigate(
                            "artisan_home"
                        ) {

                            popUpTo(0)

                        }

                    }

                }

        }

        composable("login") {

            LoginScreen(

                onNavigateToRegister = {

                    navController.navigate(
                        "register"
                    )

                },

                onLoginSuccess = { role ->

                    if (role == "Buyer") {

                        navController.navigate(
                            "buyer_home"
                        )

                    } else {

                        navController.navigate(
                            "artisan_home"
                        )

                    }

                }

            )

        }

        composable("register") {

            RegisterScreen(

                onNavigateToLogin = {

                    navController.navigate(
                        "login"
                    )

                },

                onLoginSuccess = { role ->

                    if (role == "Buyer") {

                        navController.navigate(
                            "buyer_home"
                        )

                    } else {

                        navController.navigate(
                            "artisan_home"
                        )

                    }

                }

            )

        }

        composable("buyer_home") {

            BuyerHomeScreen(

                onProductClick = { product ->

                    val productId = product.id

                    navController.navigate(

                        "product_detail/$productId"

                    )

                },

                onProfileClick = {

                    navController.navigate(
                        "profile"
                    )

                },

                onLogoutClick = {

                    com.google.firebase.auth.FirebaseAuth
                        .getInstance()
                        .signOut()

                    navController.navigate("login") {

                        popUpTo(0)

                    }

                }

            )

        }

        composable(

            route =
                "product_detail/{productId}",

            arguments = listOf(

                navArgument("productId") {

                    type = NavType.StringType

                }

            )

        ) { backStackEntry ->

            val productId =

                backStackEntry.arguments
                    ?.getString("productId")
                    ?: ""

            ProductDetailScreen(

                productId = productId,

                onImageClick = { imageUrl ->

                    val encodedUrl = URLEncoder.encode(

                        imageUrl,

                        "UTF-8"

                    )

                    navController.navigate(

                        "fullscreen_image/$encodedUrl"

                    )

                }

            )

        }

        composable("profile") {

            ProfileScreen()

        }

        composable(

            route =
                "fullscreen_image/{imageUrl}",

            arguments = listOf(

                navArgument("imageUrl") {

                    type = NavType.StringType

                }

            )

        ) { backStackEntry ->

            val imageUrl = URLDecoder.decode(

                backStackEntry.arguments
                    ?.getString("imageUrl")
                    ?: "",

                "UTF-8"

            )

            FullScreenImageScreen(

                imageUrl = imageUrl,

                onBackClick = {

                    navController.popBackStack()

                }

            )

        }

        composable(

            route =
                "fullscreen_image/{imageUrl}",

            arguments = listOf(

                navArgument("imageUrl") {

                    type = NavType.StringType

                }

            )

        ) { backStackEntry ->

            val imageUrl = URLDecoder.decode(

                backStackEntry.arguments
                    ?.getString("imageUrl")
                    ?: "",

                "UTF-8"

            )

            FullScreenImageScreen(

                imageUrl = imageUrl,

                onBackClick = {

                    navController.popBackStack()

                }

            )

        }

        composable("artisan_home") {

            ArtisanHomeScreen(

                onNavigateToAddProduct = {

                    navController.navigate(
                        "add_product"
                    )

                },

                onNavigateToMyProducts = {

                    navController.navigate(
                        "my_products"
                    )

                },

                onProfileClick = {

                    navController.navigate(
                        "profile"
                    )

                },

                onLogoutClick = {

                    com.google.firebase.auth.FirebaseAuth
                        .getInstance()
                        .signOut()

                    navController.navigate("login") {

                        popUpTo(0)

                    }

                }

            )

        }

        composable("my_products") {

            MyProductsScreen(

                onEditClick = { product ->

                    val productJson = URLEncoder.encode(

                        Gson().toJson(product),

                        "UTF-8"

                    )

                    navController.navigate(

                        "edit_product/$productJson"

                    )

                }

            )

        }

        composable(

            route =
                "edit_product/{product}",

            arguments = listOf(

                navArgument("product") {

                    type = NavType.StringType

                }

            )

        ) { backStackEntry ->

            val productJson = URLDecoder.decode(

                backStackEntry.arguments
                    ?.getString("product")
                    ?: "",

                "UTF-8"

            )

            val product = Gson().fromJson(

                productJson,

                Product::class.java

            )

            EditProductScreen(
                product = product
            )

        }

        composable("add_product") {

            AddProductScreen()

        }

    }

}