# Casos de Prueba — Sistema AulaLogic

| ID | Escenario | Entrada / Acción | Resultado Esperado |
| :--- | :--- | :--- | :--- |
| CP-01 | Inicio sin archivo previo | Ejecutar el programa sin `datos/estudiantes.txt` | Informa que no existe el archivo e inicia con `0` registros recuperados. |
| CP-02 | Registro de estudiante válido | Código `E001`, nombre `Mateo Salazar`, notas `17`, `16`, `18` | Registra al estudiante y muestra confirmación. |
| CP-03 | Código duplicado | Registrar nuevamente el código `E001` | Rechaza el registro por código ya existente. |
| CP-04 | Nota fuera de rango | Ingresar calificación `-1` o `22` | Pide ingresar nuevamente una nota válida entre `0` y `20`. |
| CP-05 | Buscar estudiante | Buscar código `E001` y luego buscar `E999` | Muestra los datos de `E001` y avisa que `E999` no fue encontrado. |
| CP-06 | Reporte académico | Elegir opción `4` con estudiantes registrados | Muestra total, promedio general, conteo por estado y mejor promedio. |
| CP-07 | Guardar y cargar datos | Elegir opción `5` o `6` y volver a abrir el programa | Guarda en `datos/estudiantes.txt` y recupera los datos al iniciar. |