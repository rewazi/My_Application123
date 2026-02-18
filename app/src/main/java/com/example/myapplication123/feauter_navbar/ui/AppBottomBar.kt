package com.example.myapplication123.feauter_navbar.logic.ui

import android.R.attr.contentDescription
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.myapplication123.core.navigation.AppDestanation
import kotlinx.coroutines.selects.select

@Composable
fun AppBottomBar(
    currentRoute: String?,
    onHomeClick: () -> Unit,
    onCreateClick: () -> Unit,
    onProfileClick: () -> Unit,
) {
    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == AppDestanation.HOME,
            onClick = onHomeClick,
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home ") },
            label = {Text("AVALEHEL")}
        )
        NavigationBarItem(
            selected = currentRoute == AppDestanation.CREATE,
            onClick = onCreateClick,
            icon = { Icon(Icons.Filled.AddCircle, contentDescription = "Create ") },
            label = {Text("Create")}
        )
        NavigationBarItem(
            selected = currentRoute == AppDestanation.PROFILE,
            onClick = onProfileClick,
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile ") },
            label = {Text("profile")}
        )
    }
}