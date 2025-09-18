package com.btech.kotlinbasecamp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.btech.kotlinbasecamp.R

@Composable
fun TopBar(
    title: String,
    rightButtonTitle: String,
    onBack: () -> Unit,
    onSave: () -> Unit,
    showBack: Boolean,
    showPadding: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = if (showPadding) 12.dp else 0.dp),
    ) {
        if (showBack) {
            Image(
                painter = painterResource(id = R.drawable.ic_back),
                contentDescription = "Back",
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(44.dp)
                    .clickable { onBack() }
            )
        }

        Text(
            text = title,
            color = Color(0xFF1C1E22),
            fontWeight = FontWeight.W500,
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.align(Alignment.Center)
        )

        Text(
            text = rightButtonTitle,
            color = Color(0xFF002FFF),
            fontWeight = FontWeight.W500,
            fontSize = 18.sp,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .clickable { onSave() }
        )
    }
}
