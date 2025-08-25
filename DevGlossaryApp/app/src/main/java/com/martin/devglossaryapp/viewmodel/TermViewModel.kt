package com.martin.devglossaryapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.martin.devglossaryapp.glossary.data.TermDatabase
import com.martin.devglossaryapp.glossary.data.TermEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TermViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = TermDatabase.getDatabase(application).termDao()

    val allTerms = dao.getAllTerms()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun insertTerm(term: TermEntity, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            dao.insertTerm(term)
            onComplete?.invoke()
        }
    }
}
