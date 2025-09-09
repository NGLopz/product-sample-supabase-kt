package com.example.manageproducts.presentation.feature.flavors.details

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.annotation.ExperimentalCoilApi
import com.example.manageproducts.presentation.feature.productdetails.ProductDetailsViewModel

@OptIn(ExperimentalCoilApi::class)
@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun FlavorDetailsScreen(
    modifier: Modifier = Modifier,
    viewModel: FlavorDetailViewModel = hiltViewModel(),
    navController: NavController,
    flavorId: String?,
){

}