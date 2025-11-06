package com.example.nature.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "amphibians")
@Serializable
data class Amphibian(
    @PrimaryKey
    val name: String,
    val type: String,
    val description: String,
    val img_src: String,
    var isFavorite: Boolean = false
)
