package com.example.mycounterappwithsateflow.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mycounterappwithsateflow.IncrementCounterViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun MainComposable(
    modifier: Modifier = Modifier,
    viewModel: IncrementCounterViewModel
) {

    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel.uiEvent) {
        viewModel.uiEvent.collectLatest { event ->
            when (event) {
                is IncrementCounterViewModel.UiEvent.Toast -> Toast.makeText(
                    context, event.message, Toast.LENGTH_SHORT
                ).show()

                else -> {}
            }
        }
    }
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding), 
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = uiState.count.toString())

            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = { viewModel.onAction(action = IncrementCounterViewModel.UiAction.CounterClickAction) }) {
                Text(text = "Increase Counter")
            }

        }

    }
}

