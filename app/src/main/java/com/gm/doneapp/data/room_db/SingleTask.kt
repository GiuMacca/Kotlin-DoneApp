package com.gm.doneapp.data.room_db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class SingleTask(
    @PrimaryKey(autoGenerate =true)
    val id: Int = 0,
    val taskTitle: String,
    val isDone: Boolean = false
)
