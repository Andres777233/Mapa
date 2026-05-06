package com.example.mapsdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import com.example.mapsdemo.ui.theme.MapsDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MapsDemoTheme {
                MapsAppContent()
            }
        }
    }
}

// Definición de las pestañas disponibles
sealed class MapTab(val label: String, val icon: @Composable () -> Unit) {
    object GoogleMaps : MapTab(
        label = "Google Maps",
        icon = { Icon(Icons.Default.Map, contentDescription = "Google Maps") }
    )
    object Mapbox : MapTab(
        label = "Mapbox",
        icon = { Icon(Icons.Default.LocationOn, contentDescription = "Mapbox") }
    )
}

@Composable
fun MapsAppContent() {
    val tabs = listOf(MapTab.GoogleMaps, MapTab.Mapbox)
    var selectedIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = { tab.icon() },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            when (selectedIndex) {
                0 -> GoogleMapsScreen()
                1 -> MapboxScreen()
            }
        }
    }
}
