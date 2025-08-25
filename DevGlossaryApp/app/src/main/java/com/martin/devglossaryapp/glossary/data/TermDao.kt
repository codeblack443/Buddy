package com.martin.devglossaryapp.glossary.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TermDao {

    // Get all terms (Flow for auto updates)
    @Query("SELECT * FROM terms ORDER BY id DESC")
    fun getAllTerms(): Flow<List<TermEntity>>

    // Insert new term
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTerm(term: TermEntity)

    // Update term
    @Update
    suspend fun updateTerm(term: TermEntity)

    // Delete term
    @Delete
    suspend fun deleteTerm(term: TermEntity)
}
