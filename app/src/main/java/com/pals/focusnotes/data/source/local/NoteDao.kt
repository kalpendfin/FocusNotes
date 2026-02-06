package com.pals.focusnotes.data.source.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Query("SELECT * FROM notes")
    fun observeAll() : Flow<List<LocalNote>>

    @Query("SELECT * FROM notes")
    fun observeById(noteId:String): Flow<LocalNote>

    @Query("SELECT * FROM notes")
    suspend fun getAll(): List<LocalNote>

    @Query("SELECT * FROM notes WHERE id=:noteId")
    suspend fun getById(noteId: String): LocalNote?

    @Upsert
    suspend fun upsert(note: LocalNote)

    @Upsert
    suspend fun updateAll(notes: List<LocalNote>)

    @Query("DELETE FROM notes WHERE id=:noteId")
    suspend fun deleteById(noteId: String)

    @Query("DELETE FROM notes")
    suspend fun deleteAll()
}