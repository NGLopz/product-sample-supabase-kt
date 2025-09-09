package com.example.manageproducts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.manageproducts.presentation.navigation.BlankDestination
import com.example.manageproducts.presentation.navigation.FlavorListDestination
import com.example.manageproducts.presentation.navigation.ProductDetailsDestination
import com.example.manageproducts.presentation.navigation.ProductListDestination
import com.example.manageproducts.presentation.navigation.drawer.DrawerContent
import com.example.manageproducts.presentation.navigation.navRegistration
import com.example.manageproducts.ui.theme.ManageProductsTheme
import dagger.hilt.android.AndroidEntryPoint
import io.github.jan.supabase.SupabaseClient
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var supabaseClient: SupabaseClient

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ManageProductsTheme {
                // A surface container using the 'background' color from the theme
                val navController = rememberNavController()
                val currentBackStack by navController.currentBackStackEntryAsState()
                val currentDestination = currentBackStack?.destination
                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                val currentBackStackEntry by navController.currentBackStackEntryAsState()
                val canNavigateBack = navController.previousBackStackEntry != null
                val screenTitles = mapOf(
                    BlankDestination.route to "Inicio",
                    ProductListDestination.route to "Productos",
                    ProductDetailsDestination.route to "Editar producto",
                    FlavorListDestination.route to "Sabores"
                )

                val currentTitle = screenTitles[currentDestination?.route] ?: "Bruji Snacks"

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        Surface(
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(280.dp), // ancho típico de drawer
                            color = MaterialTheme.colorScheme.surface // o cualquier color sólido
                        ) {
                            DrawerContent { route ->
                                scope.launch { drawerState.close() }
                                navController.navigate(route)
                            }
                        }
                    }
                ) {
                    val currentBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = currentBackStackEntry?.destination?.route

                    val isRootScreen = currentRoute == BlankDestination.route ||
                                       currentRoute == ProductListDestination.route ||
                                       currentRoute == FlavorListDestination.route
                    val snackBarHostState = remember { SnackbarHostState() }
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = { Text(currentTitle) },
                                navigationIcon = {
                                    if (isRootScreen) {
                                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                                        }
                                    } else {
                                        IconButton(onClick = { navController.popBackStack() }) {
                                            Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                                        }
                                    }
                                }
                            )
                        },
                        snackbarHost = { SnackbarHost(snackBarHostState) }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = BlankDestination.route,
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            navRegistration(navController)
                        }
                    }
                }

            }
        }
    }
}