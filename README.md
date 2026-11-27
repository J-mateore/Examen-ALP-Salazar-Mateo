# Examen-ALP-Salazar-Mateo

## 1. Identificación

| Campo | Detalle |
| :--- | :--- |
| Universidad | Universidad Técnica de Ambato - FISEI |
| Carrera | Ingeniería de Software |
| Asignatura | Algoritmos y Lógica de Programación |
| Estudiante | SALAZAR MATEO |
| Fecha | 27/11/2026 |
| Variante asignada | Sistema AulaLogic — Gestión académica por consola |
| Lenguaje | Java |

## 2. Descripción del problema
La Universidad Técnica de Ambato necesita un sistema por consola que permita registrar, consultar, procesar y almacenar las calificaciones de los estudiantes de una asignatura. El sistema conserva los registros al cerrar el programa (archivo de texto) y genera indicadores del rendimiento académico del curso.

## 3. Estructura del repositorio
```text
Examen-ALP-Salazar-Mateo/
|-- README.md
|-- src/
|   |-- Main.java
|   |-- Estudiante.java
|   |-- GestionAcademica.java
|   `-- GestorArchivos.java
|-- datos/
|   `-- estudiantes.txt
|-- docs/
|   |-- Analisis.md
|   `-- CasosDePrueba.md
`-- evidencias/
    `-- salida_consola.txt
---
## 4. Compilación y ejecución
Desde la carpeta raíz del proyecto (importante, porque el programa usa la ruta relativa `datos/estudiantes.txt`):

```bash
javac src/*.java
java -cp src Main
---
## 5. Funcionalidades implementadas
- **Registro de estudiantes** con validación: código único, código y nombre no vacíos, calificaciones de 0 a 20 (se vuelve a pedir si son incorrectas).
- **Procesamiento:** cálculo de promedio sin división entera y clasificación del estado académico del estudiante (`APROBADO`, `SUPLETORIO`, `REPROBADO`).
- **Consulta por código**, con mensaje informativo si no existe.
- **Reporte académico:** total de estudiantes, promedio general, cantidad por estado y mejor promedio. Controla lista vacía.
- **Persistencia en `datos/estudiantes.txt`** con `PrintWriter` / `FileWriter` y `BufferedReader` / `FileReader`, recuperación automática al iniciar, manejo de excepciones y tratamiento de archivo inexistente. El archivo se reescribe completo, sin duplicar registros.
- **Menú** que se repite hasta elegir la opción 6; antes de salir se guardan los registros. Las opciones incorrectas no cierran el programa.
---
## 6. Limitaciones
- El programa debe ejecutarse desde la carpeta raíz del proyecto.
- Si el código ya existe al registrar, se cancela el registro y se vuelve al menú (no se vuelve a pedir el código).
- Las líneas inválidas del archivo se omiten con un aviso en pantalla.
- En caso de empate en el promedio máximo se muestra el primer estudiante registrado con ese valor.
---
## 7. Control de versiones
1. Análisis y estructura inicial.
2. Implementación de clases y registro.
3. Procesamiento y persistencia.
4. Documentación, evidencias y cierre.
