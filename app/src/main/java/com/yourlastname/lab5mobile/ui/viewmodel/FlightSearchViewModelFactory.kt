package com.yourlastname.lab5mobile.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.yourlastname.lab5mobile.data.repository.FlightRepository

class FlightSearchViewModelFactory(
    private val repository: FlightRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return FlightSearchViewModel(repository) as T
    }
}