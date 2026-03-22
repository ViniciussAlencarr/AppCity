package com.example.appcity.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.appcity.ui.navigation.NavigationItem

@Composable
fun AppCityNavigationRail(
    currentRoute: String,
    onTabSelected: (NavigationItem) -> Unit,
) {
    NavigationRail {
        NavigationItem.entries.forEach { item ->
            NavigationRailItem(
                selected = currentRoute == item.name,
                onClick = {
                    onTabSelected(item)
                },
                icon = {
                    Icon(
                        item.icon,
                        contentDescription = stringResource(item.label)
                    )
                },
                label = { Text(stringResource(item.label)) }
            )
        }
    }
}