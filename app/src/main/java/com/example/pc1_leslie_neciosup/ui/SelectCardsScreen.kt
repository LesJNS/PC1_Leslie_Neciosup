package com.example.pc1_leslie_neciosup.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pc1_leslie_neciosup.data.viewmodel.GameViewModel

@Composable
fun SelectCardsScreen(vm: GameViewModel, onStart: () -> Unit) {
    // Slider value needs to be float
    var sliderValue by remember { mutableFloatStateOf(2f) }
    val count = sliderValue.toInt()

    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("¿Cuántas cartas deseas? (2 a 5)")
        
        Spacer(modifier = Modifier.height(16.dp))

        // Slider range 2 to 5
        Slider(
            value = sliderValue,
            onValueChange = { sliderValue = it },
            valueRange = 2f..5f,
            // steps = 2 means (2, 3, 4, 5) -> 3 intervals between 2 and 5
            steps = 2,
            modifier = Modifier.fillMaxSize(0.8f)
        )

        Text("Seleccionado: $count")
        
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            // Start the game flow
            vm.startGame(count)
            // Navigate to game screen
            onStart()
        }) {
            Text("Repartir")
        }
    }
}
