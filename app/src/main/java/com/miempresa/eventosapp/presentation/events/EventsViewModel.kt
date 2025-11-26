package com.miempresa.eventosapp.presentation.events

import androidx.lifecycle.ViewModel
import com.miempresa.eventosapp.domain.model.Event
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class EventsViewModel @Inject constructor(): ViewModel() {

    private val _events = MutableStateFlow<List<Event>>(emptyList())
    val events: StateFlow<List<Event>> = _events.asStateFlow()

    init {
        loadMockEvents()
    }

    private fun loadMockEvents(){
        _events.value = listOf(
            Event(
                id = "1",
                title = "Concierto de Rock",
                description = "Gran concierto con las mejores bandas",
                date = "2025-12-01",
                location = "Estadio Nacional",
                category = "Música",
                price = 50.0,
                attendees = 150,
                capacity = 500
            ),
            Event(
                id = "2",
                title = "Conferencia Tech",
                description = "Las últimas tendencias en tecnología",
                date = "2025-12-15",
                location = "Centro de Convenciones",
                category = "Tecnología",
                price = 0.0,
                attendees = 80,
                capacity = 200
            ),
            Event(
                id = "3",
                title = "Festival Gastronómico",
                description = "Prueba los mejores platos de la ciudad",
                date = "2025-12-20",
                location = "Parque Kennedy",
                category = "Gastronomía",
                price = 30.0,
                attendees = 200,
                capacity = 300
            )
        )
    }

}