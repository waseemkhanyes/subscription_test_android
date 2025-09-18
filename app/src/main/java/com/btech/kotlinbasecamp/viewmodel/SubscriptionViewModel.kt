package com.btech.kotlinbasecamp.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.btech.kotlinbasecamp.R
import com.btech.kotlinbasecamp.model.AppData
import java.text.SimpleDateFormat
import java.util.*

class SubscriptionViewModel : ViewModel() {

    val apps = listOf(
        AppData(R.drawable.ic_netflix, "Netflix"),
        AppData(R.drawable.amazon, "Amazon"),
        AppData(R.drawable.apple, "Apple"),
        AppData(R.drawable.newyorktimes, "New York Times"),
        AppData(R.drawable.spotify, "Spotify"),
        AppData(R.drawable.wsj, "Wall Street Journal"),
    )
    val categories = listOf(
        AppData(R.drawable.subsrciption, "Subscription"),
        AppData(R.drawable.utility, "Utility"),
        AppData(R.drawable.card, "Card Payment"),
        AppData(R.drawable.ic_money_2, "Loan"),
        AppData(R.drawable.rent, "Rent"),
    )
    val frequencies = listOf(
        AppData(R.drawable.subsrciption, "Weekly"),
        AppData(R.drawable.utility, "Monthly"),
        AppData(R.drawable.ic_money_2, "Annually"),
    )
    val remindMeList = listOf(
        AppData(null, "On due date"),
        AppData(null, "1 day before"),
        AppData(null, "2 days before"),
        AppData(null,"1 week before"),
    )

    var selectedApp by mutableStateOf(apps.first())
    var amount by mutableStateOf("50.00")
    var selectedCategory by mutableStateOf(categories[3])
    var startDate by mutableStateOf(currentDateString())
    var selectedFrequency by mutableStateOf(frequencies.first())
    var selectedRemindMeList by mutableStateOf(remindMeList.first())
    var remindMe by mutableStateOf("2 days before")
    var active by mutableStateOf(true)

    fun updateDate(millis: Long) {
        startDate = formatDate(millis)
    }

    private fun currentDateString(): String = formatDate(System.currentTimeMillis())

    private fun formatDate(millis: Long): String =
        SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(millis))
}
