package com.pals.focusnotes.ui.screens

import androidx.compose.foundation.layout.width
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pals.focusnotes.ui.components.drawer.DrawerBody
import com.pals.focusnotes.ui.components.drawer.DrawerHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FocusNotesApp() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val navController = rememberNavController()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(340.dp),
                drawerContainerColor = Color(0xFFFFFFFF),//MaterialTheme.colorScheme.primary,//
                drawerShape = MaterialTheme.shapes.large,
                drawerContentColor = Color.Black,
            ) {
                DrawerHeader()
                DrawerBody()
            }
        }) {
//        NotesListScreen(drawerState)
        NavHost(
            navController = navController,
            startDestination = "notes_list"
        ) {
            composable("notes_list") {
                NotesListScreen(drawerState = drawerState,
                    onFABClick = {
                        navController.navigate("add_note") 
                    })
            }
            composable("add_note") {
                AddNoteScreen(drawerState = drawerState)
            }
        }
    }
}

@Preview
@Composable
fun FocusNotesAppPreview() {
    FocusNotesApp()
}