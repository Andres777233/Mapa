# Maps Demo App 🗺

Proyecto Android que integra **Google Maps SDK** y **Mapbox Maps SDK** usando **Jetpack Compose**.

## Estructura del proyecto

```
app/
└── src/main/java/com/example/mapsdemo/
    ├── MainActivity.kt         # Navegación por tabs (Google Maps / Mapbox)
    ├── GoogleMapsScreen.kt     # Mapa de Colorado con marcadores, polilínea y polígono
    ├── MapboxScreen.kt         # Mapa de Helsinki con anotaciones y viewport state
    ├── MapboxInitializer.kt    # Inicializa el token público de Mapbox
    └── ui/theme/Theme.kt       # Tema Material3
```

## ¿Qué hace cada pantalla?

### 🗺 Google Maps (pestaña 1)
- Mapa en modo **TERRAIN** sobre las montañas de Colorado
- **Marcadores** para cada montaña (rojo = la más alta)
- **Polilínea** conectando las 5 montañas
- **Polígono semitransparente** sobre la región
- Tarjeta de información al tocar un marcador
- Basado en: [Google Maps Platform 101 Codelab](https://developers.google.com/codelabs/maps-platform/maps-platform-101-compose)

### 📍 Mapbox (pestaña 2)
- Mapa sobre **Helsinki, Finlandia** (coordenadas del ejemplo oficial)
- **`rememberMapViewportState`** para control declarativo de la cámara
- **`PointAnnotation`** con etiquetas de texto para cada punto
- **`PolylineAnnotation`** conectando los puntos
- Info card al tocar una anotación con `interactionsState.onClicked`
- Basado en: [Mapbox Jetpack Compose Guide](https://docs.mapbox.com/android/maps/guides/using-jetpack-compose/)

---

## Setup — Configuración de tokens

### 1. Google Maps API Key

1. Abre [Google Cloud Console](https://console.cloud.google.com/)
2. Crea un proyecto y habilita **Maps SDK for Android**
3. Crea una **API Key** en *APIs & Services → Credentials*
4. Pega la clave en `gradle.properties`:

```properties
GOOGLE_MAPS_API_KEY=AIzaSy...
```

### 2. Mapbox Tokens

Necesitas **dos tokens** de [account.mapbox.com](https://account.mapbox.com/):

| Token | Prefix | Uso |
|-------|--------|-----|
| **Secret token** | `sk.` | Descargar el SDK del repositorio Maven (solo en build) |
| **Public token** | `pk.` | Mostrar el mapa en runtime |

En `gradle.properties`:
```properties
MAPBOX_DOWNLOADS_TOKEN=sk.eyJ...   # Token secreto (scope: DOWNLOADS:READ)
MAPBOX_ACCESS_TOKEN=pk.eyJ...      # Token público
```

En `MapboxInitializer.kt`, actualiza la línea:
```kotlin
MapboxOptions.accessToken = "pk.TU_TOKEN_AQUI"
```

> ⚠️ **No subas `gradle.properties` con tokens reales a Git.** Agrégalo a `.gitignore`.

---

## Dependencias principales

```toml
# Google Maps Compose
google-maps-compose = "com.google.maps.android:maps-compose:6.2.1"

# Mapbox Compose extension
mapbox-maps-compose = "com.mapbox.extension:maps-compose:11.9.0"
```

---

## Referencias

- [Google Maps SDK for Android – Codelab Compose](https://developers.google.com/codelabs/maps-platform/maps-platform-101-compose)
- [Mapbox Maps SDK for Android – Jetpack Compose](https://docs.mapbox.com/android/maps/guides/using-jetpack-compose/)
- [Maps Compose GitHub (Google)](https://github.com/googlemaps/android-maps-compose)
- [Mapbox Compose App Examples](https://github.com/mapbox/mapbox-maps-android/tree/main/compose-app)
