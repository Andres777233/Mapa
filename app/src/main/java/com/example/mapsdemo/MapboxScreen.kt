package com.example.mapsdemo

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mapbox.geojson.Point
import com.mapbox.maps.MapboxExperimental
import com.mapbox.maps.dsl.cameraOptions
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.annotation.generated.PointAnnotation
import com.mapbox.maps.extension.compose.annotation.generated.PolylineAnnotation
import com.mapbox.maps.extension.compose.annotation.rememberAnnotationClickBehavior

// -----------------------------------------------------------------------
// Datos de puntos de interés en Helsinki, Finlandia
// (coordenadas del ejemplo oficial de Mapbox: Point(25.004, 60.239))
// -----------------------------------------------------------------------
data class Place(val name: String, val lng: Double, val lat: Double, val info: String)

val helsinkiPlaces = listOf(
    Place("Mercado Central",   24.9531, 60.1673, "El famoso Kauppahalli junto al mar"),
    Place("Catedral de Helsinki", 24.9503, 60.1699, "Icónica catedral luterana blanca"),
    Place("Fortaleza de Suomenlinna", 24.9878, 60.1454, "Fortaleza UNESCO en isla"),
    Place("Parque Esplanadi",  24.9436, 60.1674, "Parque principal del centro"),
    Place("Temppeliaukio",     24.9252, 60.1726, "Iglesia excavada en roca")
)

val helsinkiCenter = Point.fromLngLat(24.9454, 60.1699)

// -----------------------------------------------------------------------
// Pantalla Mapbox
// -----------------------------------------------------------------------
@OptIn(MapboxExperimental::class)
@Composable
fun MapboxScreen() {

    // rememberMapViewportState: controla la cámara de manera declarativa
    val mapViewportState = rememberMapViewportState {
        setCameraOptions {
            center(helsinkiCenter)
            zoom(12.0)
            pitch(0.0)
            bearing(0.0)
        }
    }

    var selectedPlace by remember { mutableStateOf<Place?>(null) }

    Box(modifier = Modifier.fillMaxSize()) {

        // ── Mapa Mapbox ─────────────────────────────────────────────────
        MapboxMap(
            modifier = Modifier.fillMaxSize(),
            mapViewportState = mapViewportState
        ) {

            // ── Polilínea que conecta los puntos de interés ─────────────
            PolylineAnnotation(
                points = helsinkiPlaces.map { Point.fromLngLat(it.lng, it.lat) }
            ) {
                lineColor = Color(0xFF1976D2)
                lineWidth = 3.0
                lineOpacity = 0.7
            }

            // ── Anotaciones de puntos (marcadores) ──────────────────────
            helsinkiPlaces.forEach { place ->
                PointAnnotation(
                    point = Point.fromLngLat(place.lng, place.lat)
                ) {
                    // Color distinto para el primer punto
                    iconColor = if (place.name == "Mercado Central")
                        Color(0xFFE53935)
                    else
                        Color(0xFF1976D2)

                    iconSize = 1.5
                    textField = place.name
                    textSize = 11.0
                    textOffset = listOf(0.0, 2.0)
                    textColor = Color(0xFF212121)

                    interactionsState.onClicked {
                        selectedPlace = place
                        true
                    }
                }
            }
        }

        // ── Tarjeta de información al tocar un marcador ─────────────────
        selectedPlace?.let { place ->
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                androidx.compose.foundation.layout.Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = place.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = place.info,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Lng: ${place.lng}, Lat: ${place.lat}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // ── Etiqueta SDK ─────────────────────────────────────────────────
        Card(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.85f)
            )
        ) {
            Text(
                text = "📍 Mapbox Maps SDK · Compose",
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
