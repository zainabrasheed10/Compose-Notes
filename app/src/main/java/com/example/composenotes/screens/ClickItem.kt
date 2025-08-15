package com.example.composenotes.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import com.example.composenotes.NoteItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.composenotes.NoteViewModel
import com.example.composenotes.navigation.NotesPages

@Composable
fun ClickItem(
    viewModel: NoteViewModel,
    navController: NavHostController
) {
    val notes by viewModel.allNotes.observeAsState(emptyList())

    LazyColumn {
        items(notes) { note ->
            NoteItem(
                note = note,
                onEditClick = {
                    navController.navigate(NotesPages.EditNotes.passId(note.id))
                },
                onDeleteClick = { viewModel.delete(note) }
            )
        }
    }
}

@Composable
fun EditNoteScreen(
    noteId: Int,
    viewModel: NoteViewModel,
    navController: NavHostController
) {
    val notes by viewModel.allNotes.observeAsState(emptyList())
    val note = notes.find { it.id == noteId }

    var title by remember { mutableStateOf(note?.title) }
    var content by remember { mutableStateOf(note?.content ?: "") }

    Column(modifier = Modifier.padding(20.dp)) {
        Spacer(Modifier.height(16.dp))
        title?.let {
            OutlinedTextField(
                value = it,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = content,
            onValueChange = { content = it },
            label = { Text("Content") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                note?.let {
                val updatedNote = it.copy(title = title ?: "", content = content)
                viewModel.update(updatedNote)
                navController.popBackStack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Update Note")
        }
    }
}
