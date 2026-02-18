package com.example.myapplication123.feature_profile.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProfileScreen(
    darkTheme: Boolean,
    onDarkModeChange: (Boolean) -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(all=24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Profile Screen",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )



        Text(
            text = if (darkTheme) "daark mode: on"
            else "dark mode: off",
            color = MaterialTheme.colorScheme.onBackground
        )
        Switch(
            checked = darkTheme,
            onCheckedChange = onDarkModeChange
        )
    }

}
