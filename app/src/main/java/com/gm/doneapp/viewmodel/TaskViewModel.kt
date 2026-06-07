package com.gm.doneapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gm.doneapp.data.room_db.SingleTask
import com.gm.doneapp.data.room_db.TaskDB
import com.gm.doneapp.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


// AndroidViewModel e  non Viewmodle perchè serve contesto globale
class TaskViewModel(application: Application) : AndroidViewModel(application){

    // init di DAO con istanza singleton del db
    private val dataAccessObj = TaskDB.getDatabase(application).taskDataAccessObj()

    private val repository = TaskRepository(dataAccessObj) // Il viewModel parla solo con repository

    // Tutte le coroutine
    fun addTask(task: SingleTask){
        viewModelScope.launch {
            repository.insert(task)
        }
    }

    fun updateTask(task: SingleTask){
        viewModelScope.launch {
            repository.update(task)
        }
    }

    fun deleteTask(task: SingleTask){
        viewModelScope.launch {
            repository.delete(task)
        }
    }

    val allTasks: StateFlow<List<SingleTask>> = repository.getAllTask()
        .stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(3000), // 3 secondi prima di bloccare il Flow
            // in caso di app in background per esempio
        emptyList()
        )


}