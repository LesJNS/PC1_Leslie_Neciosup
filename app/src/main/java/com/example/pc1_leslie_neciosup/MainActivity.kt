package com.example.pc1_leslie_neciosup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pc1_leslie_neciosup.data.viewmodel.GameViewModel
import com.example.pc1_leslie_neciosup.ui.GameScreen
import com.example.pc1_leslie_neciosup.ui.SelectCardsScreen
import com.example.pc1_leslie_neciosup.ui.theme.PC1_Leslie_NeciosupTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm = remember { GameViewModel() }
            var screen by remember { mutableStateOf("select") }

            when (screen) {
                "select" -> SelectCardsScreen(vm) { screen = "game" }
                "game" -> GameScreen(vm)
            }
        }

    }
}
