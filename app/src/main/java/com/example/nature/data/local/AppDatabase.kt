package com.example.nature.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.nature.data.model.Amphibian

@Database(entities = [Amphibian::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun amphibianDao(): AmphibianDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "amphibian_database"
                )
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}