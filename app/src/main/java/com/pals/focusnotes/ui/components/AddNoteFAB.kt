package com.pals.focusnotes.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AddNoteFAB(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val scope = rememberCoroutineScope()
    ExtendedFloatingActionButton(
        onClick =
            onClick,
        icon = { Icon(Icons.Filled.Add, contentDescription = "Add note") },
        text = { Text(text = "Add Note") },
        modifier = modifier.padding(16.dp)
    )
}

@Preview
@Composable
fun AddNoteFABPreview() {
    AddNoteFAB(onClick = {})
}