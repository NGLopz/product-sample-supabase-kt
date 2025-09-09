package com.example.manageproducts.presentation.feature.flavors.flavorlist

import android.annotation.SuppressLint
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.rememberDismissState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.navigation.NavController
import com.example.manageproducts.presentation.navigation.AddFlavorDestination
import com.example.manageproducts.presentation.navigation.AddProductDestination
import com.example.manageproducts.presentation.navigation.ProductDetailsDestination
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun FlavorListScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: FlavorListViewModel = hiltViewModel(),
) {
    val isLoading by viewModel.isLoading.collectAsState(initial = false)
    val swipeRefreshState = rememberSwipeRefreshState(isRefreshing = isLoading)
    val lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        // Create an observer that triggers our remembered callbacks
        // for sending analytics events
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_START) {
                viewModel.getFlavors()
            }
        }
        // Add the observer to the lifecycle
        lifecycleOwner.lifecycle.addObserver(observer)

        // When the effect leaves the Composition, remove the observer
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    SwipeRefresh(state = swipeRefreshState, onRefresh = { viewModel.getFlavors() }) {
        Scaffold(
            floatingActionButton = {
                AddFlavorButton(onClick = { navController.navigate(AddFlavorDestination.route) })
            }
        ) { padding ->
            Column(modifier = modifier.padding(paddingValues = padding)) {

                val flavorList = viewModel.flavorList.collectAsState(initial = listOf()).value
                if (!flavorList.isNullOrEmpty()) {
                    LazyColumn(
                        modifier = modifier.padding(padding),
                        contentPadding = PaddingValues(5.dp)
                    ) {
                        itemsIndexed(
                            items = flavorList,
                            key = { _, flavor -> flavor.name }) { _, item ->
                            val state = rememberDismissState(
                                confirmStateChange = {
                                    if (it == DismissValue.DismissedToStart) {
                                        // Handle item removed
                                        viewModel.removeItem(item)
                                    }
                                    true
                                }
                            )
                            SwipeToDismiss(
                                state = state,
                                background = {
                                    val color by animateColorAsState(
                                        targetValue = when (state.dismissDirection) {
                                            DismissDirection.StartToEnd -> MaterialTheme.colorScheme.primary
                                            DismissDirection.EndToStart -> MaterialTheme.colorScheme.primary.copy(
                                                alpha = 0.2f
                                            )
                                            null -> Color.Transparent
                                        }
                                    )
                                    Box(
                                        modifier = modifier
                                            .fillMaxSize()
                                            .background(color = color)
                                            .padding(16.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Delete,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = modifier.align(Alignment.CenterEnd)
                                        )
                                    }

                                },
                                dismissContent = {
                                    FlavorListItem(
                                        flavor = item,
                                        modifier = modifier,
                                        onClick = {
                                            navController.navigate(
                                                ProductDetailsDestination.createRouteWithParam(
                                                    item.uuid
                                                )
                                            )
                                        },
                                    )
                                },
                                directions = setOf(DismissDirection.EndToStart),
                            )
                        }
                    }
                } else {
                    Text("La lista de sabores esta vacia")
                }
            }


        }
    }
}

@Composable
private fun AddFlavorButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    FloatingActionButton(
        modifier = modifier,
        onClick = onClick,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = null,
        )
    }
}