package com.vicoel.composecalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.vicoel.composecalculator.ui.theme.ComposeCalculatorTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeCalculatorTheme {
                CalculatorApp()

            }
        }
    }
}

@Composable
fun CalculatorApp(){
    var expression by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    CalculatorScreen(expression, result, onBttnClick = { label ->
        when(label){
            "AC" -> {
                expression = ""
                result = ""
            }
            "⌫" -> {
                expression = expression.dropLast(1)
            }
            "=" -> {
                result = evaluateExpression(expression)
            }
            else -> {
                expression += label
            }
        }
    })

}

@Composable
fun CalculatorScreen(expression: String, result: String, onBttnClick: (String) -> Unit){
    Scaffold( modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.Bottom
        ) {
            DisplayArea(expression, result)
            HorizontalDivider()
            CalculatorButtonGrid(onBttnClick = onBttnClick)
        }

    }

}

