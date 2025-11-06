package com.example.nature.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.nature.data.model.Amphibian

@Database(entities = [Amphibian::class], version = 1, exportSchema = false)
abstract class AmphibianDatabase : RoomDatabase() {
    abstract fun amphibianDao(): AmphibianDao

    companion object {
        @Volatile
        private var Instance: AmphibianDatabase? = null

        fun getDatabase(context: Context): AmphibianDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context.applicationContext, AmphibianDatabase::class.java, "amphibian_database")
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
