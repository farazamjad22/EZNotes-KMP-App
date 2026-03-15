package com.eznotes

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.eznotes.ui.addnote.AddNoteScreen
import com.eznotes.ui.home.HomeScreen
import com.eznotes.ui.theme.EZNotesTheme

@Composable
fun App() {
    EZNotesTheme {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            composable("home") {
                HomeScreen(
                    onAddNoteClick = { navController.navigate("add_note") },
                    onNoteClick = { noteId -> navController.navigate("add_note?noteId=$noteId") }
                )
            }
            composable(
                route = "add_note?noteId={noteId}",
                arguments = listOf(
                    navArgument("noteId") {
                        type = NavType.LongType
                        defaultValue = -1L
                    }
                )
            ) {
                AddNoteScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}
