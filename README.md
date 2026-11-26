# Lab08 — MVVM + Room

Aplicación de tareas en Jetpack Compose que aplica la arquitectura MVVM con flujo
unidireccional de datos (UDF) y persistencia local con Room.

## Funcionalidades

- Agregar tareas desde el campo de texto.
- Marcar y desmarcar una tarea como completada (el texto se tacha).
- Eliminar una tarea individual con el ícono de papelera de cada tarjeta.
- Filtrar la lista con los chips Todas / Pendientes / Completadas.
- Eliminar todas las tareas con el botón inferior.
- Estado vacío cuando el filtro no tiene resultados.

## Arquitectura

- `data/Task.kt`: entidad `@Entity` con `id`, `description` e `is_completed`.
- `data/TaskDao.kt`: operaciones `@Query`, `@Insert`, `@Update` y `@Delete` con `suspend`.
- `data/TaskDatabase.kt`: base de datos Room con la entidad `Task`.
- `ui/TaskViewModel.kt`: expone la lista y el filtro como `StateFlow` y ejecuta el DAO en
  `viewModelScope`.
- `ui/TaskScreen.kt`: la vista solo lee el estado y envía eventos al ViewModel.
- `MainActivity.kt`: crea la base de datos, el DAO y el ViewModel.

## Stack

- Kotlin 2.2.10
- Jetpack Compose (BOM 2026.02.01)
- Room 2.8.5 con KSP
- Android Gradle Plugin 9

## Cómo ejecutar

1. Abrir el proyecto en Android Studio con JDK 17 o superior.
2. Sincronizar Gradle.
3. Ejecutar en un emulador o dispositivo con API 24 o superior.

Para generar el APK de depuración:

```
gradlew assembleDebug
```

## Notas

- Se usa KSP en lugar de kapt porque con Kotlin 2.2 el procesador de kapt falla.
- Room 2.6.1 no compila con Kotlin 2.2; se actualizó a 2.8.5.
- En `gradle.properties` se agregó `android.disallowKotlinSourceSets=false` porque KSP
  registra sus fuentes generadas de esa manera con el Kotlin integrado de AGP 9.
