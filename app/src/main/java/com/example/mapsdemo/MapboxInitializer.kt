package com.example.mapsdemo

import android.content.Context
import androidx.startup.Initializer
import com.mapbox.maps.MapboxOptions

/**
 * Inicializador de Mapbox usando Jetpack App Startup.
 *
 * Coloca tu token público (pk.xxx) en BuildConfig.MAPBOX_ACCESS_TOKEN
 * o directamente como string aquí para pruebas.
 *
 * IMPORTANTE: El token público (pk.*) es diferente al token secreto (sk.*)
 * que se usa solo para descargar el SDK en el repositorio Maven.
 */
class MapboxInitializer : Initializer<Unit> {
    override fun create(context: Context) {
        // Reemplaza con tu token público pk.xxx de https://account.mapbox.com/
        MapboxOptions.accessToken = BuildConfig.MAPBOX_ACCESS_TOKEN.ifEmpty {
            "pk.TU_TOKEN_PUBLICO_AQUI"
        }
    }

    override fun dependencies(): List<Class<out Initializer<*>>> = emptyList()
}
