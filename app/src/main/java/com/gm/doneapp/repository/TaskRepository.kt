package com.gm.doneapp.repository

import com.gm.doneapp.data.room_db.SingleTask
import com.gm.doneapp.data.room_db.TaskDataAccessObj
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dataAccessObj: TaskDataAccessObj) { // DI del dataAccessObj

    // Operazioni delegate

    suspend fun insert(task: SingleTask) = dataAccessObj.insertTask(task)

    suspend fun update(task: SingleTask) = dataAccessObj.updateTask(task)

    suspend fun delete(task: SingleTask) = dataAccessObj.deleteTask(task)

    fun getAllTask() : Flow<List<SingleTask>>{
        return dataAccessObj.getAllTasks()
    }


}