package com.pals.focusnotes.data.repository

import com.pals.focusnotes.data.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {

    fun getNotesStream(): Flow<List<Note>>

    suspend fun createNote(title: String, content: String):String

    suspend fun refresh()

    suspend fun getNote(noteId: String, forceUpdate: Boolean = false): Note?

    suspend fun updateNote(noteId: String, title: String, content: String, isStarred: Boolean)
}