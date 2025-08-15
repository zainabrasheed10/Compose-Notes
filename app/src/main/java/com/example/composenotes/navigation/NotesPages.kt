package com.example.composenotes.navigation

sealed class NotesPages(val route: String) {
    object Home : NotesPages("home")
    object AddNotes : NotesPages("add_notes")
    object EditNotes : NotesPages("edit_notes/{noteId}") {
        fun passId(noteId: Int) = "edit_notes/$noteId"
    }
}
