package com.martin.devglossaryapp.glossary.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [TermEntity::class], version = 1, exportSchema = false)
abstract class TermDatabase : RoomDatabase() {
    abstract fun termDao(): TermDao

    companion object {
        @Volatile
        private var INSTANCE: TermDatabase? = null

        fun getDatabase(context: Context): TermDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    TermDatabase::class.java,
                    "term_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
