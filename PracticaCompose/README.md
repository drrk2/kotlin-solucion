# Práctica: Introducción a Jetpack Compose con Kotlin

Aplicación Android de ejemplo que cubre los componentes y conceptos solicitados en la práctica.

## Funcionalidades
- Pantalla de perfil construida con Jetpack Compose y Material 3.
- `Text`, `Button`, `OutlinedTextField` y `Image`.
- Organización con `Column`, `Row` y `Box`.
- Estado reactivo con `remember` y `mutableStateOf`.
- Contador de Me gusta y botón para reiniciarlo.
- Lista desplazable con `LazyColumn` y elementos `Card`.
- `Modifier` para tamaño, padding, fondo, forma y alineación.
- Función `@Preview`.

## Requisitos
- Android Studio Koala o posterior.
- JDK 17.
- Android SDK 35 (mínimo Android 7.0 / API 24).

## Ejecutar
1. Descomprime el ZIP.
2. Abre la carpeta `PracticaCompose` desde Android Studio.
3. Espera la sincronización de Gradle.
4. Selecciona un emulador o conecta un dispositivo Android con depuración USB.
5. Pulsa **Run**.

Si Android Studio solicita instalar componentes del SDK, acepta la instalación.

## Publicar en GitHub
Crea un repositorio vacío en GitHub llamado `PracticaJetpackCompose` (o el nombre que prefieras). Después, desde una terminal en esta carpeta:

```bash
git init
git add .
git commit -m "Implementa práctica de introducción a Jetpack Compose"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/TU_REPOSITORIO.git
git push -u origin main
```

Sustituye la URL por la URL real del repositorio creado. No se incluye un enlace ficticio.

## Evidencias
La carpeta `Evidencias` contiene vistas de referencia del diseño, no capturas de una ejecución real. Para completar la entrega, ejecuta la app y reemplázalas o complementa el documento con capturas tomadas desde el emulador/dispositivo.

## Estructura
- `app/src/main/java/.../MainActivity.kt`: interfaz y estado.
- `app/src/main/res/drawable/avatar.xml`: imagen vectorial local.
- `app/src/main/res/values`: recursos de tema y nombre.
