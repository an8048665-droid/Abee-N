package com.example.data.repository

import com.example.data.local.VideoDao
import com.example.data.model.VideoHistory
import kotlinx.coroutines.flow.Flow

class VideoRepository(private val videoDao: VideoDao) {
    val allVideoHistory: Flow<List<VideoHistory>> = videoDao.getAllVideoHistory()

    suspend fun insertVideo(video: VideoHistory): Long {
        return videoDao.insertVideo(video)
    }

    suspend fun deleteVideoById(id: Int) {
        videoDao.deleteVideoById(id)
    }

    suspend fun clearHistory() {
        videoDao.clearAllHistory()
    }
}
