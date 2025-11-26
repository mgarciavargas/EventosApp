package com.miempresa.eventosapp.domain.model

import android.provider.CalendarContract

data class Event(
    val id: String,
    val title: String,
    val description: String,
    val date: String,
    val location: String,
    val category: String,
    val imageUrl: String? = null,
    val price: Double = 0.0,
    val attendees: Int = 0,
    val capacity: Int = 100
)