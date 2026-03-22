package com.example.appcity.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.appcity.ui.navigation.NavigationItem


@Composable
fun AppCityBottomAppBar(
    currentScreen: String,
    onTabSelected: (NavigationItem) -> Unit
) {
    NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
        NavigationItem.entries.forEach { item ->
            NavigationBarItem(
                selected = currentScreen == item.name,
                onClick = {
                    onTabSelected(item)
                },
                icon = {
                    Icon(
                        item.icon,
                        contentDescription = stringResource(item.label)
                    )
                },
                label = { Text(text = stringResource(item.label)) }
            )
        }
    }
}
