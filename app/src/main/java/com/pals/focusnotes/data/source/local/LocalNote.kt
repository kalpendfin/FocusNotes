package com.pals.focusnotes.data.source.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID


@Entity (tableName = "notes")
data class LocalNote(
    @PrimaryKey val id: UUID = UUID.randomUUID(),
    val title: String,
    val content: String,
    val createdTime: Long = System.currentTimeMillis(),
    val isStarred: Boolean
)