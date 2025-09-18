package com.btech.kotlinbasecamp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import com.btech.kotlinbasecamp.R
import androidx.compose.material3.*
import androidx.compose.material3.BottomSheetDefaults.DragHandle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.btech.kotlinbasecamp.viewmodel.SubscriptionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheets(
    viewModel: SubscriptionViewModel,
    showAppSheet: Boolean, onAppDismiss: () -> Unit,
    showAmountSheet: Boolean, onAmountDismiss: () -> Unit,
    showCategorySheet: Boolean, onCategoryDismiss: () -> Unit,
    showFrequencySheet: Boolean, onFrequencyDismiss: () -> Unit,
    showRemindMeSheet: Boolean, onRemindMeDismiss: () -> Unit,
    sheetState: SheetState
) {
    if (showAppSheet) {
        ModalBottomSheet(onDismissRequest = onAppDismiss, sheetState = sheetState, containerColor = White) {
            ListSelect(
                headerText = "App",
                showSearch = true,
                items = viewModel.apps,
                selected = viewModel.selectedApp,
                onSelected = {
                    viewModel.selectedApp = it
                    onAppDismiss()
                },
            )
        }
    }

    if (showAmountSheet) {
        ModalBottomSheet(onDismissRequest = onAmountDismiss, sheetState = sheetState, containerColor = White) {
            AmountSheet(amount = viewModel.amount, onDone = {
                viewModel.amount = it
                onAmountDismiss()
            })
        }
    }

    if (showCategorySheet) {
        ModalBottomSheet(onDismissRequest = onCategoryDismiss, sheetState = sheetState, containerColor = White) {
            ListSelect(
                headerText = "Category",
                showSearch = false,
                items = viewModel.categories,
                selected = viewModel.selectedCategory,
                onSelected = {
                    viewModel.selectedCategory = it
                    onCategoryDismiss()
                },
            )
        }
    }

    if (showFrequencySheet) {
        ModalBottomSheet(onDismissRequest = onFrequencyDismiss, sheetState = sheetState, containerColor = White) {
            ListSelect(
                headerText = "Frequency",
                showSearch = false,
                items = viewModel.frequencies,
                selected = viewModel.selectedFrequency,
                onSelected = {
                    viewModel.selectedFrequency = it
                    onFrequencyDismiss()
                }
            )
        }
    }

    if (showRemindMeSheet) {
        val options = listOf("On due date", "1 day before", "2 days before", "1 week before")
        ModalBottomSheet(dragHandle = {
            DragHandle(
                color = Color(0xFFDBDDE2)
            )
        }, onDismissRequest = onRemindMeDismiss, sheetState = sheetState, containerColor = White) {
            ListSelect(
                headerText = "RemindMe",
                showSearch = false,
                items = viewModel.remindMeList,
                selected = viewModel.selectedRemindMeList,
                onSelected = {
                    viewModel.selectedRemindMeList = it
                    onRemindMeDismiss()
                }
            )
        }
    }
}
