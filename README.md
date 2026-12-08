# Práctica de Móviles
---

# Gunpla Collection — Gestión de Maquetas Gundam

Aplicación Android para la gestión y seguimiento de colecciones personales de maquetas Gunpla (*Gundam Plastic Models*). Permite registrar nuevos modelos, consultar detalles , evaluar el estado de montaje y administrar la colección completa.

---



---

## Requisitos e Instalación
* **Entorno de desarrollo:** Android Studio (versión Jellyfish o superior).
* **Lenguaje:** Kotlin.
* **SDK Mínimo:** API 24 (Android 7.0 Nougat).

### Compilación e Instalación
1. Clonar o descomprimir el repositorio del proyecto.
2. Abrir la carpeta del proyecto en Android Studio.
3. Esperar a que Gradle finalice la sincronización.
4. Seleccionar el emulador o tu dispositivo físico conectado.
5. Hacer clic en **Run 'app'**.

---

## Estructura de Clases y Modelo de Datos

### Modelo de Datos
La aplicación gestiona los 6 datos requeridos para cada modelo de la colección:

| Dato | Tipo Kotlin | Componente en Formulario | Descripción |
| :--- | :--- | :--- | :--- |
| `id` | `Int` | *Automático (Invisible)* | Identificador único del modelo generado por la app. |
| `modelo` | `String` | `EditText` *(Obligatorio)* | Nombre del modelo. |
| `serie` | `String` | `EditText` *(Obligatorio)* | Serie. |
| `grado` | `String` | `Spinner` | Grado de detalle. |
| `escala` | `String` | `RadioGroup` | Escala del modelo. |
| `armado` | `Boolean` | `CheckBox` | Estado de montaje. |

### Arquitectura y Clases Principales
* **`Gunpla`** : Modelo de datos con los 6 campos del elemento.
* **`ColeccionGunpla`**: Fuente de datos compartida en memoria con los 3 elementos de ejemplo iniciales y las funciones para añadir, buscar por ID, borrar un elemento y borrar todos.
* **`MainActivity`**: Pantalla principal que contiene la lista, el botón flotante, el mensaje de lista vacía y el menú de opciones.
* **`FormularioActivity`**: Pantalla de registro que valida los dos campos obligatorios antes de guardar.
* **`DetalleActivity`**: Es la pantalla donde se muestra la información de un modelo concreto. Recibe su identificador y permite eliminarlo después de confirmar la acción.
* **`GunplaAdapter`**: Es el encargado de mostrar los elementos en el RecyclerView, creando y rellenando las tarjetas con su información.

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



