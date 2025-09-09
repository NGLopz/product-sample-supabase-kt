package com.example.manageproducts.presentation.feature.blank

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.manageproducts.presentation.navigation.AuthenticationDestination

@Composable
fun BlankScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
) {
    Scaffold { padding ->
    androidx.compose.material3.Button(modifier = modifier.fillMaxWidth().padding(20.dp), onClick = {
                 navController.navigate(AuthenticationDestination.route)
             }) {
                 Text("Authentication feature")
    }
}
}
