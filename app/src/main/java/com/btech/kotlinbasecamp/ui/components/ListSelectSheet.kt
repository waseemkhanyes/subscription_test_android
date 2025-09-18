package com.btech.kotlinbasecamp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.btech.kotlinbasecamp.model.AppData
import kotlin.collections.forEach
import com.btech.kotlinbasecamp.R

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
) {

    OutlinedTextField(
        value = query,
        shape = RoundedCornerShape(16.dp),
        onValueChange = onQueryChange,
        textStyle = TextStyle(
            color = Color(0xFF1C1E22),
            fontWeight = FontWeight.W400,
            fontSize = 13.sp
        ),
        placeholder = { Text("Search", style = TextStyle(
            color = Color(0xFF98A2B3),
            fontWeight = FontWeight.W400,
            fontSize = 13.sp
        )) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Gray
            )
        },
        singleLine = true,
        modifier = Modifier.fillMaxWidth().height(44.dp).border(width = 1.dp, color = Color(0xFFD0D5DD), shape = RoundedCornerShape(16.dp))
    )
}

@Composable
fun ListSelect(
    items: List<AppData>,
    selected: AppData,
    onSelected: (AppData) -> Unit,
    headerText: String,
    showSearch: Boolean
) {
    Column(Modifier
        .padding(horizontal = 16.dp)
        .background(color = White)) {
        TopBar(
            showPadding = false,
            showBack = false,
            title = headerText,
            rightButtonTitle = "Done",
            onBack = { /* TODO */ },
            onSave = { /* TODO */ },
        )
        Spacer(Modifier.height(8.dp))
        if (showSearch)
        SearchBar("", onQueryChange = {

        })
        Spacer(Modifier.height(8.dp))
        items.forEach { item ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .clickable { onSelected(item) }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (item.icon != 0) {
                    item.icon?.let { Image(painterResource(id = it), contentDescription = item.name, modifier = Modifier.size(24.dp)) }
                    Spacer(Modifier.width(12.dp))
                }
                Text(text = item.name, modifier = Modifier.weight(1f), style = TextStyle(
                    color = Color(0xFF1C1E22),
                    fontWeight = FontWeight.W400,
                    fontSize = 16.sp
                ))
                if (item == selected) {
                    Icon(painter = painterResource(id = R.drawable.check_circle), tint = Color(0xFF002FFF), contentDescription = null)
                }
            }
            Divider(color = Color(0xFFE6E8EB))
        }
    }
}
