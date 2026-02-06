package com.pals.focusnotes.ui.components.drawer

import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DrawerBody() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        DrawerItem("Notes", Icons.Default.Add)
        DrawerItem("Trash", Icons.Default.Delete)
        DrawerItem("Settings", Icons.Default.Settings)
    }
}

@Preview
@Composable
fun DrawerPreview() {
    DrawerBody()
}