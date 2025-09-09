package com.example.manageproducts.presentation.navigation.drawer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.manageproducts.presentation.navigation.BlankDestination
import com.example.manageproducts.presentation.navigation.FlavorListDestination
import com.example.manageproducts.presentation.navigation.ProductListDestination

@Composable
fun DrawerContent(onDestinationClicked: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Menú", modifier = Modifier.padding(16.dp))
        DrawerItem("Inicio", BlankDestination.route, Icons.Default.Home, onDestinationClicked)
        DrawerItem("Productos", ProductListDestination.route, Icons.Default.ShoppingCart, onDestinationClicked)
        DrawerItem("Sabores", FlavorListDestination.route, Icons.Default.ShoppingCart, onDestinationClicked)

    }
}

