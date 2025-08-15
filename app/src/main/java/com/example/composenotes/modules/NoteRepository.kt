package com.example.composenotes.modules

import androidx.lifecycle.LiveData
import com.example.composenotes.entities.Note
import com.example.composenotes.entities.NoteDao
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepository @Inject constructor(private val dao : NoteDao) {
    val allNotes : LiveData<List<Note>> = dao.getAllNotes()

    suspend fun insertNote(note: Note) = dao.insertNote(note)
    suspend fun updateNote(note: Note) = dao.updateNote(note)
    suspend fun deleteNote(note: Note) = dao.deleteNote(note)

}