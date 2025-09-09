package com.example.manageproducts.presentation.feature.flavors.add

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.manageproducts.R
import com.example.manageproducts.domain.usecase.flavors.CreateFlavorUseCase
import com.example.manageproducts.presentation.feature.addproduct.composables.FailScreen
import com.example.manageproducts.presentation.feature.addproduct.composables.LoadingScreen
import com.example.manageproducts.presentation.feature.addproduct.composables.SuccessScreen

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddFlavorScreen (
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: AddFlavorViewModel = hiltViewModel(),
) {

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigateUp()
                    }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                title = {
                    Text(
                        text = stringResource(R.string.add_product_text_screen_title),
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                },
            )
        }
    ) { padding ->
        val navigateAddProductSuccess =
            viewModel.navigateAddFlavorSuccess.collectAsState(initial = null).value
        val isLoading =
            viewModel.isLoading.collectAsState(initial = null).value
        if (isLoading == true) {
            LoadingScreen(message = "Agregando Sabor",
                onCancelSelected = {
                    navController.navigateUp()
                })
        } else {
            when (navigateAddProductSuccess) {
                null -> {
                    Column(
                        modifier = modifier
                            .padding(padding)
                            .padding(16.dp)
                            .fillMaxSize()
                    ) {
                        val name = rememberSaveable { mutableStateOf("") }
                        val price = rememberSaveable { mutableStateOf("") }
                        OutlinedTextField(
                            label = {
                                Text(
                                    text = "Nombre del sabor",
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.titleMedium
                                )
                            },
                            maxLines = 2,
                            shape = RoundedCornerShape(32),
                            modifier = modifier.fillMaxWidth(),
                            value = name.value,
                            onValueChange = {
                                name.value = it
                            },
                        )
                        Spacer(modifier = modifier.height(12.dp))
                        Spacer(modifier = modifier.height(12.dp))
                        Spacer(modifier = modifier.weight(1f))
                        OutlinedButton(
                            modifier = modifier
                                .fillMaxWidth(),
                            onClick = {
                                navController.navigateUp()
                            }) {
                            Text(text = "Cancelar")
                        }
                        Spacer(modifier = modifier.height(12.dp))
                        Button(
                            modifier = modifier.fillMaxWidth(),
                            onClick = {
                                viewModel.onCreateFlavor(
                                    name = name.value
                                )
                            }) {
                            Text(text = "Agregar Sabor")
                        }
                    }
                }
                is CreateFlavorUseCase.Output.Success -> {
                    SuccessScreen(
                        message = "Sabor agregado",
                        onMoreAction = {
                            viewModel.onAddMoreFlavorSelected()
                        },
                        onNavigateBack = {
                            navController.navigateUp()
                        })
                }
                is CreateFlavorUseCase.Output.Failure -> {
                    val resonMessage = rememberSaveable {
                        mutableStateOf(handleError(navigateAddProductSuccess))
                    }
                    FailScreen(modifier = modifier.padding(16.dp),
                        message = "Fail to Add Product",
                        reason = resonMessage.value,
                        onRetrySelected = {
                            viewModel.onRetrySelected()
                        },
                        onNavigateBack = { navController.navigateUp() }
                    )
                }

            }
        }

    }
}

private fun handleError(failResult: CreateFlavorUseCase.Output.Failure): String {
    return when (failResult) {
        is CreateFlavorUseCase.Output.Failure.InternalError -> {
            "Internal Error"
        }
        is CreateFlavorUseCase.Output.Failure.BadRequest -> {
            "Bad request"
        }
        is CreateFlavorUseCase.Output.Failure.Conflict -> {
            "Conflict"
        }
        is CreateFlavorUseCase.Output.Failure.Unauthorized -> {
            "Unauthorized"
        }
        else -> {
            "Internal Error"
        }
    }

}