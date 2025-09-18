package com.btech.kotlinbasecamp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


@Composable
fun HeaderCard(iconRes: Int?, title: String, price: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = White,
        border = BorderStroke(width = 1.dp, color = Color(0xFFF5F5F5) ),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (iconRes != null)
            Image(painterResource(id = iconRes), contentDescription = null, modifier = Modifier.size(40.dp))
            Column(Modifier.padding(start = 12.dp)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium)
                Text(text = price, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            }
        }
    }
}