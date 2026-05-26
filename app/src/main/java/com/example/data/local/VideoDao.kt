package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.VideoHistory
import kotlinx.coroutines.flow.Flow

@Dao
interface VideoDao {
    @Query("SELECT * FROM video_history ORDER BY timestamp DESC")
    fun getAllVideoHistory(): Flow<List<VideoHistory>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVideo(video: VideoHistory): Long

    @Query("DELETE FROM video_history WHERE id = :id")
    suspend fun deleteVideoById(id: Int)

    @Query("DELETE FROM video_history")
    suspend fun clearAllHistory()
}
