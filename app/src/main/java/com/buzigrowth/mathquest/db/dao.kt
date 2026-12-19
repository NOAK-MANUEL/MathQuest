package com.buzigrowth.mathquest.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {

    @Insert
    suspend fun insert(progress: ProgressEntity)

    @Query("SELECT * FROM progress ORDER BY level ASC")
     fun getAllProgress(): Flow<List<ProgressEntity>>

    @Query("SELECT * FROM progress WHERE level = :level")
     suspend fun getByLevel(level: Int): ProgressEntity?

    @Update
    suspend fun updateProgress(progress: ProgressEntity)
}