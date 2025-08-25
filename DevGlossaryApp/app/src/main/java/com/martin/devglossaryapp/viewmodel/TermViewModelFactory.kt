package com.martin.devglossaryapp.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class TermViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TermViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TermViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
