package com.martin.devglossaryapp.glossary.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "terms")
data class TermEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val keyword: String,
    val definition: String,
    val language: String,
    val tutorial: String = ""
)
