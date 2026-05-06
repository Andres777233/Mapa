package com.example.mapsdemo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

// -----------------------------------------------------------------------
// Datos: montañas de Colorado (como el codelab de Google Maps)
// -----------------------------------------------------------------------
data class Mountain(val name: String, val lat: Double, val lng: Double, val elevation: Int)

val coloradoMountains = listOf(
    Mountain("Mount Elbert",      39.1178, -106.4454, 4399),
    Mountain("Mount Massive",     39.1875, -106.4757, 4397),
    Mountain("Mount Harvard",     38.9244, -106.3204, 4395),
    Mountain("La Plata Peak",     39.0294, -106.4729, 4372),
    Mountain("Uncompahgre Peak",  38.0716, -107.4621, 4361)
)

// Centro aproximado de las montañas de Colorado
val coloradoCenter = LatLng(38.9964, -106.5462)

// -----------------------------------------------------------------------
// Pantalla principal de Google Maps
// -----------------------------------------------------------------------
@Composable
fun GoogleMapsScreen() {
    // Estado de la cámara — posicionada sobre Colorado
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(coloradoCenter, 7f)
    }

    // Marcador seleccionado actualmente
    var selectedMountain by remember { mutableStateOf<Mountain?>(null) }

    // Propiedades del mapa
    val mapProperties = remember {
        MapProperties(
            mapType = MapType.TERRAIN, // Tipo de mapa: terreno (ideal para montañas)
            isMyLocationEnabled = false
        )
    }

    // Configuración de la UI del mapa
    val uiSettings = remember {
        MapUiSettings(
            zoomControlsEnabled = true,
            compassEnabled = true,
            myLocationButtonEnabled = false
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {

        // ── Google Map ──────────────────────────────────────────────────
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = mapProperties,
            uiSettings = uiSettings
        ) {

            // Marcadores para cada montaña
            coloradoMountains.forEach { mountain ->
                Marker(
                    state = MarkerState(position = LatLng(mountain.lat, mountain.lng)),
                    title = mountain.name,
                    snippet = "Elevación: ${mountain.elevation} m",
                    // Marcador rojo para la más alta, azul para las demás
                    icon = BitmapDescriptorFactory.defaultMarker(
                        if (mountain.name == "Mount Elbert")
                            BitmapDescriptorFactory.HUE_RED
                        else
                            BitmapDescriptorFactory.HUE_AZURE
                    ),
                    onClick = {
                        selectedMountain = mountain
                        false // false = mostrar info window por defecto
                    }
                )
            }

            // Polilínea que conecta las montañas en orden de elevación
            Polyline(
                points = coloradoMountains.map { LatLng(it.lat, it.lng) },
                color = Color(0xFF1565C0),
                width = 5f
            )

            // Polígono que enmarca la región de las dos montañas más altas
            Polygon(
                points = listOf(
                    LatLng(39.25, -106.60),
                    LatLng(39.25, -106.30),
                    LatLng(38.90, -106.30),
                    LatLng(38.90, -106.60)
                ),
                fillColor = Color(0x221565C0),
                strokeColor = Color(0xFF1565C0),
                strokeWidth = 3f
            )
        }

        // ── Tarjeta de información (aparece al tocar un marcador) ───────
        selectedMountain?.let { mountain ->
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = mountain.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Elevación: ${mountain.elevation} metros",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Lat: ${mountain.lat}, Lng: ${mountain.lng}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // ── Etiqueta del tipo de mapa ────────────────────────────────────
        Card(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.85f)
            )
        ) {
            Text(
                text = "🗺  Google Maps SDK · Compose",
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
