package com.gm.doneapp.data.room_db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
// Collega SingleTask a TaskDataAccessObj
@Database(entities = [SingleTask::class], version = 1)
abstract class TaskDB : RoomDatabase (){

    abstract  fun taskDataAccessObj(): TaskDataAccessObj // ritorna istanza DAO


    companion object{
        @Volatile  // visibilità
        private var INSTANCE: TaskDB? = null

        // Per avere uns sola istanza, Singleton
        fun getDatabase(context: Context) : TaskDB{
            return INSTANCE?: synchronized(this){ // synchronized per evitare "due" creazioni in contemporanea
                Room.databaseBuilder(
                    context.applicationContext, // globale
                    TaskDB::class.java,
                    "tasks_db"
                ).fallbackToDestructiveMigration().build().also {
                    INSTANCE = it
                }
            }
        }
    }
}