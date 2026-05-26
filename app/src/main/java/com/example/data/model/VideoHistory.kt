package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "video_history")
data class VideoHistory(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val prompt: String,
    val videoUrl: String,
    val duration: String,
    val quality: String,
    val aspectRatio: String,
    val voiceOver: String,
    val style: String,
    val captionGenerated: Boolean,
    val bgMusic: String,
    val timestamp: Long = System.currentTimeMillis()
)
