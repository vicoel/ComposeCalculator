package com.vicoel.composecalculator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import

@Composable
fun CalculatorButtonGrid(OnButtonClick: (String) -> Unit){
    val buttons = listOf(
        "AC", "%", "⌫", "÷",
        "7", "8", "9", "x",
        "4" , "5", "6", "-",
        "1", "2" , "3", "+",
        "00","0",".","="
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)

    ) {
        items(buttons){ label ->
            if(label.isNotEmpty()){
                CalculatorButton(label , onClick = { OnButtonClick() })
            }

        }
    }
    
}

@Composable
fun CalculatorButton(label:String , onClick: () -> Unit){
    Box(
        modifier = Modifier.size(75.dp)
        .background(if (label != "=") Color(0xFF1E88E5) else Color(0xFFFF9800))
        .clickable(indication = null, interactionSource = { MutableInteractionSource() }) {onClick()}
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = label,
            color = White,
            style = TextStyle(25.sp),
            fontWeight = FontWeight.Bold
        )
    }
}