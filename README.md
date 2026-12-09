# Revistas UTEQ

Aplicación académica Android en Kotlin para explorar las revistas científicas de la Universidad Técnica Estatal de Quevedo, sus ediciones y artículos. Adaptación del proyecto base entregado para la actividad; no es una aplicación oficial de la universidad.

> Estado: README publicado. El código fuente rediseñado está preparado en un ZIP, pendiente de subir al repositorio. Compilación y ejecución en emulador pendientes de verificación.

## Características de la versión preparada

- Interfaz verde y dorada con imagen institucional y catálogo de revistas.
- Ciencias Sociales y Económicas, Ciencia y Tecnología e InGenio, con actualización mediante la API pública.
- Portadas sin recorte, navegación por ediciones y artículos.
- Autores, resúmenes, DOI, lectura HTML y descarga de PDF según disponibilidad del servicio.
- Catálogo local de respaldo, estados de carga y reintento manual.
- Visor HTML con indicador de carga, regreso y recarga.

## Tecnologías

Kotlin, Android XML, Material 3, RecyclerView, Volley, Glide, WebView y DownloadManager.

## Fuentes oficiales

- [Portal de revistas UTEQ](https://revistas.uteq.edu.ec/)
- [API de revistas](https://revistas.uteq.edu.ec/ws/journals.php)
- Ediciones: `https://revistas.uteq.edu.ec/ws/issues.php?j_id={journal_id}`
- Artículos: `https://revistas.uteq.edu.ec/ws/pubs.php?i_id={issue_id}`
- [Imagen institucional UTEQ](https://www.uteq.edu.ec/comunicacion/noticia/bienvenidos-a-la-uteq-guia-practica-para-estudiantes-nuevos-2025-spa)

Las imágenes se cargan mediante Glide desde Internet y pertenecen a sus titulares.

## Instalación cuando esté publicado el código

1. Clonar el repositorio o extraer el ZIP del proyecto.
2. Abrir la raíz con `settings.gradle.kts` en Android Studio.
3. Sincronizar Gradle con conexión a Internet (configuración original: AGP 9.4.1, Gradle 9.6.0, SDK 37).
4. Ejecutar en Android 14 (API 34) o posterior.

Windows: `gradlew.bat assembleDebug`.

## Validación

Sintaxis XML revisada. No se ha confirmado la compilación, porque el entorno no pudo descargar Gradle. Las capturas nuevas se deberán obtener tras ejecutar la aplicación.

Adaptación académica para Jplazap/apprevista_UEQ.
