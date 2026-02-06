package com.pals.focusnotes.ui.screens

import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.pals.focusnotes.ui.components.AddNoteFAB
import com.pals.focusnotes.ui.components.NotesList
import com.pals.focusnotes.ui.components.TopAppBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesListScreen(drawerState: DrawerState,
                    onFABClick : () -> Unit = {}) {

    Scaffold(topBar = {
        TopAppBar(drawerState)
    }, floatingActionButton = {
        AddNoteFAB(onClick = onFABClick)
    }, content = { padding ->
        padding
        NotesList(padding)
    })
}

@Preview
@Composable
fun NotesListScreenPreview() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    NotesListScreen(drawerState)
}