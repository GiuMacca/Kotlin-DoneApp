package com.gm.doneapp.data.room_db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// DataAccessObject per le query
@Dao
interface TaskDataAccessObj {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: SingleTask)

    @Update
    suspend fun updateTask(task: SingleTask)

    @Delete
    suspend fun deleteTask(task: SingleTask)

    @Query("SELECT * FROM tasks ORDER BY id DESC")
    fun getAllTasks(): Flow<List<SingleTask>>
}