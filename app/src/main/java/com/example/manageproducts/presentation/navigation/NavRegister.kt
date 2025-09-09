package com.example.manageproducts.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.manageproducts.presentation.feature.addproduct.AddProductScreen
import com.example.manageproducts.presentation.feature.blank.BlankScreen
import com.example.manageproducts.presentation.feature.flavors.add.AddFlavorScreen
import com.example.manageproducts.presentation.feature.flavors.flavorlist.FlavorListScreen
import com.example.manageproducts.presentation.feature.signin.SignInScreen
import com.example.manageproducts.presentation.feature.productdetails.ProductDetailsScreen
import com.example.manageproducts.presentation.feature.productlist.ProductListScreen
import com.example.manageproducts.presentation.feature.signin.SignInSuccessScreen
import com.example.manageproducts.presentation.feature.signup.SignUpScreen

fun NavGraphBuilder.navRegistration(navController: NavController) {


    composable(ProductListDestination.route) {
        ProductListScreen(
            navController = navController
        )
    }

    composable(AuthenticationDestination.route) {
        SignInScreen(
            navController = navController
        )
    }

    composable(SignUpDestination.route) {
        SignUpScreen(
            navController = navController
        )
    }

    composable(AddProductDestination.route) {
        AddProductScreen(
            navController = navController
        )
    }

    composable(
        route = "${ProductDetailsDestination.route}/{${ProductDetailsDestination.productId}}",
        arguments = ProductDetailsDestination.arguments
    ) { navBackStackEntry ->
        val productId =
            navBackStackEntry.arguments?.getString(ProductDetailsDestination.productId)
        ProductDetailsScreen(
            productId = productId,
            navController = navController,
        )
    }


    composable(BlankDestination.route) {
        BlankScreen( navController = navController)
    }

    composable(FlavorListDestination.route) {
        FlavorListScreen( navController = navController)
    }
    composable(AddFlavorDestination.route) {
        AddFlavorScreen(
            navController = navController
        )
    }

}