package com.example.a211590_hadif_drnazatul_lab4.screen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class Lab4ViewModel : ViewModel() {

    private val _data = MutableStateFlow(Lab4Data())
    val data: StateFlow<Lab4Data> = _data

    fun generateData(title: String) {
        val content = generateContent(title)
        _data.value = Lab4Data(title, content)
    }
}
