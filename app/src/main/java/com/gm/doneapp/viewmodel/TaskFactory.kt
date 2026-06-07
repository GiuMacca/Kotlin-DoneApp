package com.gm.doneapp.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

@Suppress("UNCHECKED_CAST") // remove
class TaskFactory(private val application: Application) : ViewModelProvider.Factory {

    // MainActivity quando richiediamo il ViewModel
    // Verifico la classe TaskVewModel e creo l'obj
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(TaskViewModel::class.java)){
            return TaskViewModel(application) as T
        }
        throw IllegalArgumentException("Bad ViewModel")
    }
}