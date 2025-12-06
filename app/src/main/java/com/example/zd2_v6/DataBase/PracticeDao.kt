package com.example.zd2_v6.DataBase

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PracticeDao {
    @Query("SELECT * FROM practice_table ORDER BY id DESC")
    fun getAllPractices(): Flow<List<Practice>>

    @Insert
    suspend fun insert(practice: Practice)

    @Delete
    suspend fun delete(practice: Practice)
}