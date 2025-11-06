package com.example.nature.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.nature.data.model.Amphibian
import kotlinx.coroutines.flow.Flow

@Dao
interface AmphibianDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(amphibian: Amphibian)

    @Delete
    suspend fun delete(amphibian: Amphibian)

    @Query("SELECT * FROM amphibians WHERE name = :name")
    suspend fun getAmphibian(name: String): Amphibian?

    @Query("SELECT * FROM amphibians ORDER BY name ASC")
    fun getAllAmphibians(): Flow<List<Amphibian>>
}