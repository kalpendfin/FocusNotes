package com.pals.focusnotes.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun NotesList(contentPadding: PaddingValues = PaddingValues(0.dp)) {
    var notes = listOf("Note 1", "Note 2", "Note 3")
//    var notes = emptyList<String>()

    if (notes.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "No notes yet", style = MaterialTheme.typography.bodyLarge)
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
//                .padding(8.dp)
                .border(2.dp, Color.Red),
            contentPadding = contentPadding
        ) {
            items(notes) { note ->
                NoteItem()
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun NotesListPreview() {
    NotesList()
}