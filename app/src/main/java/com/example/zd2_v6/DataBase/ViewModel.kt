package com.example.zd2_v6.DataBase

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class ViewModel(application: Application) : AndroidViewModel(application) {
    private val practiceDao = DB.getDatabase(application).practiceDao()
    private val repository = repos(practiceDao)

    val allPractices = repository.allPractices

    fun insert(practice: Practice) = viewModelScope.launch {
        repository.insert(practice)
    }
}