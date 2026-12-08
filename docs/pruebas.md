## Capturas de Pantalla
| Pantalla Principal (Lista) | Formulario de Alta | Detalle del Gunpla |
| :---: | :---: | :---: |
| ![Lista](lista.png) | ![Formulario](formulario.png) | ![Detalle](detalle.png) |

*(Nota: Estas capturas corresponden a la app en idioma Inglés y con el tema claro activado).*

---

## Pruebas Realizadas

### Tabla de Casos de Prueba (10 casos)
| ID | Caso de Prueba | Pasos | Resultado Esperado | Resultado Obtenido | Estado |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **CP-01** | Carga inicial de datos | Abrir la app por primera vez. | Muestra la lista con los 3 elementos de ejemplo iniciales. | La lista carga correctamente los 3 elementos. | OK |
| **CP-02** | Alta correcta de Gunpla | Pulsar el icono de añadir, rellenar "Gundam Lfrith", "Witch from Mercury", seleccionar HG, 1/144, marcar montado y pulsar Guardar. | Muestra Toast de confirmación, cierra el formulario y la nueva tarjeta aparece en la lista. | Se añade el modelo y aparece en la lista principal. | OK |
| **CP-03** | Error por campo "Modelo" vacío | Abrir formulario, dejar "Modelo" vacío, rellenar "Serie" y pulsar Guardar. | Muestra mensaje de error en el campo Modelo, solicita el foco y NO guarda. | Salta el error en el EditText y no permite guardar. | OK |
| **CP-04** | Error por campo "Serie" vacío | Abrir formulario, rellenar "Modelo", dejar "Serie" vacío y pulsar Guardar. | Muestra mensaje de error en el campo Serie, solicita el foco y NO guarda. | Salta el aviso de error en el campo Serie. | OK |
| **CP-05** | Cancelar formulario | Pulsar el botón flotante para añadir uno nuevo, escribir datos y pulsar el botón Cancelar. | Cierra la pantalla del formulario sin añadir ningún elemento a la lista. | Vuelve a la lista principal sin guardar cambios. | OK |
| **CP-06** | Navegación a Detalle | Pulsar sobre la tarjeta de un Gunpla en la lista. | Abre `DetalleActivity` mostrando todos los datos específicos del modelo seleccionado. | Se muestran todos los campos correctamente. | OK |
| **CP-07** | Borrado de un elemento | En la pantalla de Detalle, pulsar "Borrar" y confirmar en el `AlertDialog`. | Muestra Toast de borrado, cierra el detalle y elimina la tarjeta de la lista. | El elemento se elimina y la lista se actualiza. | OK |
| **CP-08** | Cancelar borrado | En Detalle, pulsar "Borrar" y seleccionar "Cancelar" en el diálogo. | Cierra el diálogo y mantiene el elemento en la colección. | El elemento permanece intacto. | OK |
| **CP-09** | Borrar todos los elementos | Abrir el menú superior, seleccionar "Borrar todos" y confirmar en el diálogo. | Muestra Toast, vacía la lista y muestra automáticamente el texto de lista vacía. | La lista se vacía y aparece el mensaje de ayuda. | OK |
| **CP-10** | Navegación con botón Atrás | Pulsar el botón de cancelar del sistema en el formulario o en el detalle. | Cierra la pantalla actual con `finish()` sin hacer crecer la pila de actividades. | Regresa a la pantalla anterior correctamente. | OK |

### Matriz de Configuraciones
| Prueba de Configuración | Pasos Realizados | Resultado Esperado | Captura |
| :--- | :--- | :--- | :---: |
| **Rotación con formulario relleno** | Rellenar campos en el formulario y girar la pantalla a horizontal. | Conserva los datos introducidos sin borrar los campos. | ![Captura Rotación](rotado.jfif) |
| **Rotación con diálogo abierto** | Abrir el diálogo de confirmación de borrado y girar la pantalla. | El `AlertDialog` permanece visible y operativo. | ![Captura Diálogo](desplegable.jfif) |
| **Modo Oscuro** | Activar el tema oscuro del sistema Android. | Aplica la paleta de `values-night` garantizando contraste. | ![Captura Modo Oscuro](detalles.jfif) |
| **Idioma Inglés** | Cambiar el idioma del dispositivo a inglés. | Carga las cadenas traducidas desde `values-en/strings.xml`. | ![Captura Inglés](lista.png) |
| **Letra Grande** | Aumentar el tamaño de fuente del sistema al máximo. | Los textos se reescalan (en `sp`) sin solaparse ni cortarse. | *(Prueba realizada, sin captura específica en el repo)* |
| **Cierre de proceso** | Minimizar la app y forzar su cierre en segundo plano. | La app reinicia limpiamente sin cierres inesperados. | *(Prueba realizada, sin captura específica en el repo)* |

---

## Problemas Conocidos
* No se han detectado problemas conocidos en la versión final de la entrega.

---
