# Biblioteca LEP365

Prototipo de consola en Java para administrar material bibliográfico (libros y revistas) de una biblioteca universitaria. Los datos se almacenan en memoria mediante arreglos (sin colecciones).

## Datos del estudiante

- **Nombre completo:** Carlos Sair Pinto Páez
- **Cédula:** 32135266
- **Materia:** LEP365 programación III
- **Sección:** 3401BM remedial
- **Evaluación:** Unidad 1

## Video

- **Enlace del video:** *(https://youtu.be/C3DVUet_AWc)*

## Requisitos

- Java 23 (o compatible)
- Sin librerías externas

## Compilar y ejecutar

Desde la carpeta del proyecto:

```powershell
javac -encoding UTF8 *.java
java App
```

## Menú

```text
==== BIBLIOTECA LEP365 ====
1. Registrar material
2. Listar materiales
3. Buscar por código
4. Actualizar material
5. Eliminar material
6. Prestar material
7. Devolver material
0. Salir
```

## Funcionalidades

- **Registrar material**: permite registrar un libro o una revista.
- **Listar materiales**: muestra todos los materiales con su información y estado.
- **Buscar por código**: busca un material por código (sin distinguir mayúsculas/minúsculas).
- **Actualizar material**: modifica el título y el año de un material existente.
- **Eliminar material**: elimina un material por código (con confirmación `s/n`).
- **Prestar material**: presta un libro si está disponible (las revistas no son prestables).
- **Devolver material**: devuelve un libro prestado.

## Reglas de negocio

- Capacidad máxima: **50 materiales**.
- El **código es único** (sin distinguir mayúsculas/minúsculas).
- Título, autor, periodicidad y código no pueden quedar vacíos.
- Año, páginas y número deben ser mayores que cero.
- Los datos viven **en memoria**: al cerrar el programa se pierden.
- Entradas inválidas (opción o número) no rompen el programa.

## Pruebas

| N° | Caso de prueba | Entrada / Acción | Resultado esperado | Resultado obtenido |
|---:|---|---|---|---|
| 1 | Registrar dos materiales con el mismo código | Registrar un libro con código `L001` y luego intentar registrar otro material con código `L001` (o `l001`) | Muestra mensaje de error y no agrega el segundo | OK |
| 2 | Listar sin materiales registrados | Seleccionar la opción `2` con la biblioteca vacía | Muestra un mensaje indicando que no hay materiales registrados (no una lista vacía) | OK |
| 3 | Buscar un código inexistente | Seleccionar la opción `3` e ingresar un código no registrado (ej. `X999`) | Muestra un mensaje claro indicando que no se encontró | OK |
| 4 | Eliminar un material | Registrar varios materiales, eliminar uno por su código y luego listar | La cantidad disminuye y el listado no presenta huecos | OK |
| 5 | Prestar un libro ya prestado | Prestar un libro disponible y volver a intentar prestarlo | Se rechaza el préstamo con un mensaje indicando que ya está prestado | OK |
| 6 | Intentar prestar una revista | Registrar una revista y seleccionar la opción `6` con su código | Muestra el mensaje “Las revistas no son prestables” | OK |
| 7 | Entrada no numérica donde se espera un número | Escribir letras (ej. `abc`) en la opción del menú o en un campo numérico | Muestra mensaje de entrada inválida y solicita el dato nuevamente (no se rompe) | OK |
| 8 | Salir del programa | Seleccionar la opción `0` | El programa finaliza correctamente con el mensaje de despedida | OK |

## Estructura

- `Prestable.java` — Interfaz que define el contrato de préstamo.
- `Material.java` — Clase abstracta base para los materiales.
- `Libro.java` — Subclase de `Material` que implementa `Prestable`.
- `Revista.java` — Subclase de `Material`.
- `Biblioteca.java` — Lógica de almacenamiento y CRUD (arreglo `Material[]`).
- `App.java` — Punto de entrada, menú y lectura por consola (`Scanner`).
