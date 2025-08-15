package com.example.composenotes.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.composenotes.NoteViewModel
import com.example.composenotes.screens.AddNotes
import com.example.composenotes.screens.EditNoteScreen
import com.example.composenotes.screens.Home

@Composable
fun NavigationStack(
    navHostController: NavHostController,
    viewModel: NoteViewModel
) {
    NavHost(
        navController = navHostController,
        startDestination = NotesPages.Home.route
    ) {
        composable(NotesPages.Home.route) {
            Home(
                navHostController = navHostController,
                viewModel = viewModel
            )
        }
        composable(NotesPages.AddNotes.route) {
            AddNotes(viewModel = viewModel) {
                navHostController.popBackStack()
            }
        }
        composable(
            route = NotesPages.EditNotes.route,
            arguments = listOf(navArgument("noteId") { type = NavType.IntType })
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: -1
            EditNoteScreen(noteId = noteId, viewModel = viewModel, navController = navHostController)
        }
    }
}
