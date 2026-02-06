package com.pals.focusnotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pals.focusnotes.ui.screens.FocusNotesApp
import com.pals.focusnotes.ui.screens.NotesListScreen
import com.pals.focusnotes.ui.theme.FocusNotesTheme
import com.pals.focusnotes.ui.theme.NavigationDrawerComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
//                val drawerState = rememberDrawerState(DrawerValue.Closed)
                FocusNotesApp()
            }
        }
    }
}