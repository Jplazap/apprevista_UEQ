# Revistas UTEQ

Aplicación académica Android en Kotlin para explorar las revistas científicas de la Universidad Técnica Estatal de Quevedo, sus ediciones y artículos. Adaptación de la aplicación base entregada para la actividad; no es una aplicación oficial de la universidad.

## Características

- Inicio renovado con identidad verde y dorada, imagen institucional de la UTEQ y catálogo de revistas.
- Catálogo inicial de Ciencias Sociales y Económicas, Ciencia y Tecnología e InGenio, actualizado mediante la API pública.
- Portadas sin recorte en las tarjetas, ediciones y publicaciones.
- Consulta de autores, resúmenes, DOI, lectura HTML y descarga de PDF según disponibilidad del servicio.
- Estados de carga, reintento manual y catálogo local de respaldo; las ediciones y artículos requieren conexión.
- Visor HTML con indicador de carga, botón de regreso y recarga.

## Tecnologías

Kotlin · Android XML · Material 3 · RecyclerView · Volley · Glide · WebView · DownloadManager.

## Servicios e imágenes

- Portal: https://revistas.uteq.edu.ec/
- Revistas: https://revistas.uteq.edu.ec/ws/journals.php
- Ediciones: `https://revistas.uteq.edu.ec/ws/issues.php?j_id={journal_id}`
- Artículos: `https://revistas.uteq.edu.ec/ws/pubs.php?i_id={issue_id}`
- Imagen institucional: [Guía para estudiantes nuevos, UTEQ](https://www.uteq.edu.ec/comunicacion/noticia/bienvenidos-a-la-uteq-guia-practica-para-estudiantes-nuevos-2025-spa).

Las imágenes se solicitan por HTTPS mediante Glide; se muestran recursos de respaldo si no están disponibles. Los nombres, imágenes y publicaciones pertenecen a sus respectivos titulares. El proyecto no reclama autoría sobre ellas.

## Instalación

1. Clonar el repositorio (`git clone https://github.com/Jplazap/apprevista_UEQ.git`) o descargar el ZIP desde GitHub.
2. Abrir la carpeta que contiene `settings.gradle.kts` en Android Studio.
3. Sincronizar Gradle con conexión a Internet y con una versión compatible con el catálogo original (AGP 9.4.1, Gradle 9.6.0, SDK 37).
4. Seleccionar un dispositivo Android 14 (API 34) o posterior y ejecutar **Run**.

En Windows, desde la raíz: `gradlew.bat assembleDebug`.

## Estructura

- `app/src/main/java/com/uteq/software/apprevistascientifica/`: actividades, adaptadores, modelos, cliente API y utilidades.
- `app/src/main/res/layout/`: pantallas y tarjetas XML.
- `app/src/main/res/drawable/`: iconografía y recursos visuales.
- `gradle/`: configuración y wrapper del proyecto.

## Vista ilustrativa de compilación e interfaz

![Ilustración del proceso Gradle y maqueta de Revistas UTEQ](docs/vista-compilacion.svg)

*Maqueta técnica basada en los recursos XML y la configuración del proyecto. No es una captura real de Android Studio ni acredita una compilación exitosa.*

## Validación

Se revisó la sintaxis XML de los recursos y manifiesto. La compilación y ejecución en emulador están pendientes: el entorno de edición no pudo descargar la distribución de Gradle. No se incluyen capturas antiguas como evidencia del nuevo diseño.

Adaptación académica para el repositorio [Jplazap/apprevista_UEQ](https://github.com/Jplazap/apprevista_UEQ).
