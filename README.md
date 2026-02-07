# Android Enterprise Template

Proyecto Android con arquitectura modular usando **Jetpack Compose**, **Hilt**, y **Clean Architecture**.

## Características

- Kotlin
- Jetpack Compose
- Clean Architecture
- Multi-module
- Hilt (Inyección de dependencias)
- Fake API
- Login Feature
- Navigation
- CI/CD ready

## Requisitos

- **JDK 17** o superior
- **Android Studio Hedgehog (2023.1.1)** o superior
- **Gradle 8.2** (incluido en el wrapper)

## Instalación y Ejecución

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd android-enterprise-template
```

### 2. Compilar el proyecto

```bash
# Linux/macOS
./gradlew build

# Windows
gradlew.bat build
```

### 3. Ejecutar en emulador/dispositivo

```bash
# Conectar un dispositivo o iniciar emulador primero
./gradlew installDebug
```

O abrir el proyecto en **Android Studio** y hacer clic en ▶️ **Run**.

## Estructura del Proyecto

```
android-enterprise-template/
├── app/                          # Módulo principal de la aplicación
│   └── src/main/
│       └── kotlin/com/example/app/
│           ├── MainActivity.kt   # Entry point
│           └── App.kt            # Application class con Hilt
├── core/
│   ├── network/                  # Capa de red
│   │   └── FakeApi.kt            # API mock para autenticación
│   └── ui/                       # Componentes UI compartidos
│       └── navigation/
│           └── AppNavHost.kt     # Configuración de navegación
└── feature/
    └── login/                    # Feature de login
        ├── LoginScreen.kt        # UI de login
        └── LoginViewModel.kt     # Lógica de negocio
```

## Credenciales de Prueba

Para iniciar sesión en la aplicación:
- **Username:** `admin`
- **Password:** `admin`

## Comandos Útiles

```bash
# Limpiar build
./gradlew clean

# Construir APK de debug
./gradlew assembleDebug

# Construir APK de release
./gradlew assembleRelease

# Ejecutar tests
./gradlew test

# Verificar dependencias
./gradlew dependencies
```

## Tecnologías Utilizadas

- **Kotlin 1.9.22**
- **Jetpack Compose 1.5.8**
- **Hilt 2.50** (Inyección de dependencias)
- **Navigation Compose 2.7.6**
- **Coroutines & Flow** (Programación asíncrona)
- **Material Design 3**

## CI/CD

El proyecto incluye configuración de GitHub Actions que se ejecuta automáticamente en cada push a la rama `main`.

## Licencia

MIT
