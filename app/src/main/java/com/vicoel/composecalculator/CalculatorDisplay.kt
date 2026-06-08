package com.vicoel.composecalculator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import net.objecthunter.exp4j.ExpressionBuilder

@Composable
fun DisplayArea(expression: String, result: String){
    Column(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Bottom,
    )
    {
        Text(text = expression, style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = result, style = MaterialTheme.typography.headlineLarge)
    }
}

fun evaluateExpression(expression: String): String{
    return  try {
        val cleanExpression = expression.replace("X","*").replace("÷","/")
        val result = ExpressionBuilder(cleanExpression).build().evaluate()
        result.toString()
    }
    catch (e : Exception){
        "error"
    }

}