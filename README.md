# Práctica de Móviles
---

# Gunpla Collection — Gestión de Maquetas Gundam

Aplicación Android para la gestión y seguimiento de colecciones personales de maquetas Gunpla (*Gundam Plastic Models*). Permite registrar nuevos kits, consultar detalles de cada modelo, evaluar el estado de montaje y administrar la colección completa.

---

## Capturas de Pantalla
| Pantalla Principal (Lista) | Formulario de Alta | Detalle del Gunpla |
| :---: | :---: | :---: |
| *(Añadir captura `lista.png`)* | *(Añadir captura `formulario.png`)* | *(Añadir captura `detalle.png`)* |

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
| `nombre` | `String` | `EditText` *(Obligatorio)* | Nombre del modelo (ej. "Gundam Aerial"). |
| `serie` | `String` | `EditText` *(Obligatorio)* | Serie de origen (ej. "The Witch from Mercury"). |
| `grado` | `String` | `Spinner` | Grado de detalle (HG, RG, MG, FM, PG). |
| `escala` | `String` | `RadioGroup` | Escala del kit (1/144, 1/100, 1/60). |
| `montado` | `Boolean` | `CheckBox` | Estado de montaje (`true` / `false`). |

### Arquitectura y Clases Principales
* **`Gunpla`** (*Data class*): Modelo de datos con los 6 campos del elemento.
* **`ColeccionGunpla`** (*object*): Fuente de datos compartida en memoria con los 3 elementos de ejemplo iniciales y las funciones para añadir, buscar por ID, borrar un elemento y borrar todos.
* **`MainActivity`**: Pantalla principal que contiene la lista (`RecyclerView`), el botón flotante (+), el mensaje de lista vacía y el menú de opciones (Borrar todos / Acerca de).
* **`FormularioActivity`**: Pantalla de registro que valida los dos campos obligatorios antes de guardar.
* **`DetalleActivity`**: Pantalla de consulta individual que recibe el `id` mediante un *extra* y permite eliminar el kit seleccionado tras confirmación.
* **`GunplaAdapter`**: Adaptador del `RecyclerView` que gestiona el inflado y vinculación de las tarjetas (`MaterialCardView`) y maneja los clics de selección.

---

## Pruebas Realizadas

### Tabla de Casos de Prueba (10 casos)
| ID | Caso de Prueba | Pasos | Resultado Esperado | Resultado Obtenido | Estado |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **CP-01** | Carga inicial de datos | Abrir la app por primera vez. | Muestra la lista con los 3 elementos de ejemplo iniciales. | La lista carga correctamente los 3 elementos. | OK |
| **CP-02** | Alta correcta de Gunpla | Pulsar (+), rellenar "Gundam Lfrith", "Witch from Mercury", seleccionar HG, 1/144, marcar montado y pulsar Guardar. | Muestra Toast de confirmación, cierra el formulario y la nueva tarjeta aparece en la lista. | Se añade el modelo y aparece en la lista principal. | OK |
| **CP-03** | Error por campo "Nombre" vacío | Abrir formulario, dejar "Nombre" vacío, rellenar "Serie" y pulsar Guardar. | Muestra mensaje de error en el campo Nombre, solicita el foco y NO guarda. | Salta el error en el EditText y no permite guardar. | OK |
| **CP-04** | Error por campo "Serie" vacío | Abrir formulario, rellenar "Nombre", dejar "Serie" vacío y pulsar Guardar. | Muestra mensaje de error en el campo Serie, solicita el foco y NO guarda. | Salta el aviso de error en el campo Serie. | OK |
| **CP-05** | Cancelar formulario | Pulsar (+), escribir datos y pulsar el botón Cancelar. | Cierra la pantalla del formulario sin añadir ningún elemento a la lista. | Vuelve a la lista principal sin guardar cambios. | OK |
| **CP-06** | Navegación a Detalle | Pulsar sobre la tarjeta de un Gunpla en la lista. | Abre `DetalleActivity` mostrando todos los datos específicos del modelo seleccionado. | Se muestran todos los campos correctamente. | OK |
| **CP-07** | Borrado de un elemento | En la pantalla de Detalle, pulsar "Borrar" y confirmar en el `AlertDialog`. | Muestra Toast de borrado, cierra el detalle y elimina la tarjeta de la lista. | El elemento se elimina y la lista se actualiza. | OK |
| **CP-08** | Cancelar borrado | En Detalle, pulsar "Borrar" y seleccionar "Cancelar" en el diálogo. | Cierra el diálogo y mantiene el elemento en la colección. | El elemento permanece intacto. | OK |
| **CP-09** | Borrar todos los elementos | Abrir el menú superior, seleccionar "Borrar todos" y confirmar en el diálogo. | Muestra Toast, vacía la lista y muestra automáticamente el texto de lista vacía. | La lista se vacía y aparece el mensaje de ayuda. | OK |
| **CP-10** | Navegación con botón Atrás | Pulsar el botón de retroceso del sistema en el formulario o en el detalle. | Cierra la pantalla actual con `finish()` sin hacer crecer la pila de actividades. | Regresa a la pantalla anterior correctamente. | OK |

### Matriz de Configuraciones
| Prueba de Configuración | Pasos Realizados | Resultado Esperado | Captura |
| :--- | :--- | :--- | :---: |
| **Rotación con formulario relleno** | Rellenar campos en el formulario y girar la pantalla a horizontal. | Conserva los datos introducidos sin borrar los campos. | *(captura_giro_form.png)* |
| **Rotación con diálogo abierto** | Abrir el diálogo de confirmación de borrado y girar la pantalla. | El `AlertDialog` permanece visible y operativo. | *(captura_giro_dialogo.png)* |
| **Modo Oscuro** | Activar el tema oscuro del sistema Android. | Aplica la paleta de `values-night` garantizando contraste. | *(captura_modo_oscuro.png)* |
| **Idioma Inglés** | Cambiar el idioma del dispositivo a inglés. | Carga las cadenas traducidas desde `values-en/strings.xml`. | *(captura_ingles.png)* |
| **Letra Grande** | Aumentar el tamaño de fuente del sistema al máximo. | Los textos se reescalan (en `sp`) sin solaparse ni cortarse. | *(captura_letra_grande.png)* |
| **Cierre de proceso** | Minimizar la app y forzar su cierre en segundo plano. | La app reinicia limpiamente sin cierres inesperados. | *(captura_cierre_proceso.png)* |

---

## Problemas Conocidos
* No se han detectado problemas conocidos en la versión final de la entrega.

---

## Créditos y Licencias
* **Iconos Vectoriales:** Iconos de la librería integrada de Android Studio (Material Design Icons / Licencia Apache 2.0).
* **Icono de la App:** Icono personalizado generado mediante la herramienta *Image Asset* de Android Studio.

---

## Integrantes del Grupo
* **Integrante 1:** [Nombre y Apellidos]
* **Integrante 2:** [Nombre y Apellidos]
* **Integrante 3:** [Nombre y Apellidos]






### Documentación
- [Guía de programación en ramas](docs/GuiaRamas.md)
- Pruebas(docs/pruebas.md).



