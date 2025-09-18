package com.btech.kotlinbasecamp.ui

// ui/SubscriptionScreen.kt

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.btech.kotlinbasecamp.viewmodel.SubscriptionViewModel
import com.btech.kotlinbasecamp.ui.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionScreen(viewModel: SubscriptionViewModel = viewModel()) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var showAppSheet by remember { mutableStateOf(false) }
    var showAmountSheet by remember { mutableStateOf(false) }
    var showCategorySheet by remember { mutableStateOf(false) }
    var showFrequencySheet by remember { mutableStateOf(false) }
    var showRemindMeSheet by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopBar(
                showBack = true,
                showPadding = true,
                title = "Edit Subscription",
                rightButtonTitle = "Save",
                onBack = { /* TODO */ },
                onSave = { /* TODO */ },
            )
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F8F8))
                .padding(inner)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            HeaderCard(iconRes = viewModel.selectedApp.icon, title = viewModel.selectedApp.name, price = "$${viewModel.amount}")

            Spacer(Modifier.height(12.dp))

            SubscriptionSettingsCard(
                viewModel = viewModel,
                onAppClick = { showAppSheet = true },
                onAmountClick = { showAmountSheet = true },
                onCategoryClick = { showCategorySheet = true },
                onDateClick = { showDatePicker = true },
                onFrequencyClick = { showFrequencySheet = true },
                onRemindMeClick = { showRemindMeSheet = true },
                onActiveToggle = { viewModel.active = !viewModel.active }
            )

            Spacer(Modifier.height(20.dp))

            OutlinedButton(
                onClick = { /* TODO delete */ },
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(1.dp, Color(0xFFE6E8EB)),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFFE53935)
                )
            ) {
                Text(
                    text = "Delete",
                    style = TextStyle(color = Color(0xFFFF3F3F), fontWeight = FontWeight.W500, fontSize = 16.sp,),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

        }

        BottomSheets(
            viewModel,
            showAppSheet, { showAppSheet = false },
            showAmountSheet, { showAmountSheet = false },
            showCategorySheet, { showCategorySheet = false },
            showFrequencySheet, { showFrequencySheet = false },
            showRemindMeSheet, { showRemindMeSheet = false },
            sheetState
        )

        if (showDatePicker) {
            val datePickerState = rememberDatePickerState()
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(onClick = {
                        datePickerState.selectedDateMillis?.let { viewModel.updateDate(it) }
                        showDatePicker = false
                    }) { Text("Done") }
                },
                dismissButton = {
                    TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
                },
                modifier = Modifier.background(Color.White)
            ) {
                DatePicker(
                    state = datePickerState,
                    modifier = Modifier.background(Color.White)
                )
            }
        }

    }
}
