# Práctica de Móviles
---

# Gunpla Collection — Gestión de Maquetas Gundam

Aplicación Android para la gestión y seguimiento de colecciones personales de maquetas Gunpla (*Gundam Plastic Models*). Permite registrar nuevos kits, consultar detalles de cada modelo, evaluar el estado de montaje y administrar la colección completa.

---



---

## Requisitos e Instalación
* **Entorno de desarrollo:** Android Studio (versión Jellyfish o superior).
* **Lenguaje:** Kotlin.
* **SDK Mínimo:** API 24 (Android 7.0 Nougat).
* **Dispositivo de prueba / AVD:** `Telefono_API_37` o dispositivo físico vía USB.

### Compilación e Instalación
1. Clonar o descomprimir el repositorio del proyecto.
2. Abrir la carpeta del proyecto en Android Studio.
3. Esperar a que Gradle finalice la sincronización.
4. Seleccionar el emulador `Telefono_API_37` o tu dispositivo físico conectado.
5. Hacer clic en **Run 'app'** (`Shift + F10`).

---

## Estructura de Clases y Modelo de Datos

### Modelo de Datos (Gunpla)
La aplicación gestiona los 6 datos requeridos para cada modelo de la colección:

| Dato | Tipo Kotlin | Componente en Formulario | Descripción |
| :--- | :--- | :--- | :--- |
| `id` | `Int` | *Automático (Invisible)* | Identificador único de la maqueta generado por la app. |
| `modelo` | `String` | `EditText` *(Obligatorio)* | Nombre del modelo (ej. "Gundam Aerial"). |
| `serie` | `String` | `EditText` *(Obligatorio)* | Serie de origen (ej. "The Witch from Mercury"). |
| `grado` | `String` | `Spinner` | Grado de detalle (HG, RG, MG, FM, PG). |
| `escala` | `String` | `RadioGroup` | Escala del kit (1/144, 1/100, 1/60). |
| `armado` | `Boolean` | `CheckBox` | Estado de montaje (`true` / `false`). |

### Arquitectura y Clases Principales
* **`Gunpla`** (*Data class*): Modelo de datos con los 6 campos del elemento.
* **`ColeccionGunpla`** (*object*): Fuente de datos compartida en memoria con los 3 elementos de ejemplo iniciales y las funciones para añadir, buscar por ID, borrar un elemento y borrar todos.
* **`MainActivity`**: Pantalla principal que contiene la lista (`RecyclerView`), el botón flotante (+), el mensaje de lista vacía y el menú de opciones (Borrar todos / Acerca de).
* **`FormularioActivity`**: Pantalla de registro que valida los dos campos obligatorios antes de guardar.
* **`DetalleActivity`**: Pantalla de consulta individual que recibe el `id` mediante un *extra* y permite eliminar el kit seleccionado tras confirmación.
* **`GunplaAdapter`**: Adaptador del `RecyclerView` que gestiona el inflado y vinculación de las tarjetas (`MaterialCardView`) y maneja los clics de selección.

---


## Créditos y Licencias
* **Iconos Vectoriales:** Iconos de la librería integrada de Android Studio (Material Design Icons / Licencia Apache 2.0).
* **Icono de la App:** Icono generado por IA.

---

## Integrantes del Grupo
* **Integrante 1:** Carlos Hurtado
* **Integrante 2:** Jiakai Zhu
* **Integrante 3:** Claudia Carretero






### Documentación
- [Guía de programación en ramas](docs/GuiaRamas.md)
- [Guía de programación en ramas](docs/pruebas.md)



