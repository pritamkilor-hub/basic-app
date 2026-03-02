package com.example.mycounterappwithsateflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycounterappwithsateflow.ui.MainComposable
import com.example.mycounterappwithsateflow.ui.theme.MyCounterAppWithSateFlowTheme
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer

class MainActivity : ComponentActivity() {

    private val viewModel: IncrementCounterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCounterAppWithSateFlowTheme {
                // A surface container using the 'background' color from the theme
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    val navController = rememberNavController()

                    NavHost(
                        modifier = Modifier.padding(innerPadding),
                        navController = navController,
                        startDestination = Destination.Auth,
                    ) {
                        composable<Destination.Auth>{
                            AuthScreen {
                                navController.navigate(Destination.Profile)
                            }
                        }
                        composable<Destination.Profile>{
                            ProfileScreen {
                            navController.popBackStack()
                            }
                        }

                    }

                   /* MainComposable(
                        modifier = Modifier.padding(innerPadding),
                        viewModel = viewModel
                    )*/
                }
            }
        }
    }
}

sealed interface Destination {

    @Serializable
    data object Profile : Destination
    @Serializable
    data object Auth : Destination
}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onClick
        ) {
            Text("Profile Screen")
        }
    }
}

@Composable
fun AuthScreen(modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onClick
        ) {
            Text("Auth Screen")
        }
    }
}

@Composable
fun Greeting(name: String) {
    Text(text = "Hello $name!")
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MyCounterAppWithSateFlowTheme {
        Greeting("Android")
    }
}