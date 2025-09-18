package com.btech.kotlinbasecamp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun AmountSheet(amount: String, onDone: (String) -> Unit) {
    var value by remember { mutableStateOf(amount) }
    Column(Modifier
        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
        .background(color = White)) {
        TopBar(
            showPadding = false,
            title = "Amount",
            rightButtonTitle = "Done",
            showBack = false,
            onBack = { /* TODO */ },
            onSave = { onDone(value.ifBlank { "0" }) }
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .border(width = 1.dp, color = Color(0xFFD0D5DD), shape = RoundedCornerShape(16.dp)),
            textStyle = TextStyle(
                color = Color(0xFF1C1E22),
                fontWeight = FontWeight.W400,
                fontSize = 13.sp
            ),
            placeholder = { Text("Amount", style = TextStyle(
                color = Color(0xFF98A2B3),
                fontWeight = FontWeight.W400,
                fontSize = 13.sp
            )) },
            value = value,
            onValueChange = { new ->
                // allow only digits and dot
                if (new.isEmpty() || new.matches(Regex("\\d*(\\.\\d{0,2})?"))) {
                    value = new
                }
            },
            leadingIcon = { Text(text = "$") },
            singleLine = true
        )
        Spacer(Modifier.height(12.dp))
//        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
//            TextButton(onClick = { onDone(value.ifBlank { "0" }) }) { Text("Done") }
//        }
    }
}
