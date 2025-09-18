package com.btech.kotlinbasecamp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.btech.kotlinbasecamp.R
import com.btech.kotlinbasecamp.viewmodel.SubscriptionViewModel

@Composable
fun SubscriptionSettingsCard(
    viewModel: SubscriptionViewModel,
    onAppClick: () -> Unit,
    onAmountClick: () -> Unit,
    onCategoryClick: () -> Unit,
    onDateClick: () -> Unit,
    onFrequencyClick: () -> Unit,
    onRemindMeClick: () -> Unit,
    onActiveToggle: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {

        // First group (App, Amount, Category)
        androidx.compose.material3.Surface(
            shape = RoundedCornerShape(12.dp),
            tonalElevation = 1.dp,
            color = White,
            border = BorderStroke(width = 1.dp, color = Color(0xFFF5F5F5) ),
        ) {
            Column(Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 12.dp)) {
                SettingsRow(
                    label = "App",
                    endContent = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = viewModel.selectedApp.name, color = Color(0xFF1C1E22), fontWeight = FontWeight.W400, fontSize = 16.sp,)
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    painter = painterResource(id = R.drawable.unfold_more),
                                    contentDescription = "Unfold more",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    },
                    onClick = onAppClick
                )
                Divider(color = Color(0xFFE6E8EB))
                SettingsRow(
                    label = "Amount",
                    endContent = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "$${viewModel.amount}", color = Color(0xFF1C1E22), fontWeight = FontWeight.W400, fontSize = 16.sp,)
                        }
                    },
                    onClick = onAmountClick
                )


                Divider(color = Color(0xFFE6E8EB))
                SettingsRow(
                    label = "Category",
                    endContent = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            viewModel.selectedCategory.icon?.let { Image(painterResource(id = it), contentDescription = null, modifier = Modifier.size(20.dp)) }
                            Spacer(Modifier.width(6.dp))
                            Text(text = viewModel.selectedCategory.name, color = Color(0xFF1C1E22), fontWeight = FontWeight.W400, fontSize = 16.sp,)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                painter = painterResource(id = R.drawable.unfold_more),
                                contentDescription = "Unfold more",
                                tint = Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    },
                    onClick = onCategoryClick
                )
            }
        }

        // Second group (Date, Frequency, Remind Me, Active)
        androidx.compose.material3.Surface(
            shape = RoundedCornerShape(12.dp),
            tonalElevation = 1.dp,
            color = White,
            border = BorderStroke(width = 1.dp, color = Color(0xFFF5F5F5) ),
        ) {
            Column(Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 12.dp)) {
                SettingsRow(
                    label = "Start Date",
                    endContent = {
                        Box(
                            modifier = Modifier
                                .background(
                                    color = Color(0xFFEFEFEF),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(text = viewModel.startDate, color = Color(0xFF1C1E22), fontWeight = FontWeight.W400, fontSize = 16.sp,)
                        }
                    },
                    onClick = onDateClick
                )
                Divider(color = Color(0xFFE6E8EB))
                SettingsRow(
                    label = "Frequency",
                    endContent = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = viewModel.selectedFrequency.name, color = Color(0xFF1C1E22), fontWeight = FontWeight.W400, fontSize = 16.sp,)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                painter = painterResource(id = R.drawable.unfold_more),
                                contentDescription = "Unfold more",
                                tint = Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    },
                    onClick = onFrequencyClick
                )
                Divider(color = Color(0xFFE6E8EB))
                SettingsRow(
                    label = "Remind Me",
                    endContent = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = viewModel.remindMe, color = Color(0xFF1C1E22), fontWeight = FontWeight.W400, fontSize = 16.sp,)
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                painter = painterResource(id = R.drawable.unfold_more),
                                contentDescription = "Unfold more",
                                tint = Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    },
                    onClick = onRemindMeClick
                )
                Divider(color = Color(0xFFE6E8EB))
                SettingsRow(
                    label = "Active",
                    endContent = { Switch(checked = viewModel.active, onCheckedChange = { onActiveToggle() }, colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = Color(0xFF65C466),
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = Color(0xFFBDBDBD)
                    )) },
                    onClick = onActiveToggle
                )
            }
        }
    }
}
