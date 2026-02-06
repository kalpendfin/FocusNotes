package com.pals.focusnotes.data

data class Note(
    val id: String,
    val title: String = "",
    val content: String = "",
    val isStarred: Boolean = false,
    val createdTime: Long = System.currentTimeMillis(),
)