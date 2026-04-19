# Plan de Implementación: To-Do List con Jetpack Compose

## Propósito
El objetivo de este ejercicio es aplicar los conceptos fundamentales de Jetpack Compose para construir una interfaz declarativa, funcional y altamente reutilizable. Se pondrá especial énfasis en el manejo de estados complejos (listas) y la optimización de rendimiento mediante listas perezosas (`LazyColumn`).

---

## Fases y Tareas

### Fase 1: Definición del Modelo de Datos
- **Tarea 1.1:** Crear una clase de datos (`data class`) llamada `Task` que represente una tarea (ID, descripción, estado de completado).

### Fase 2: Creación de Componentes Reutilizables (UI Atómica)
- **Tarea 2.1:** Diseñar el Composable `TaskItem`. Debe mostrar el texto de la tarea y un checkbox para marcarla como completada.
- **Tarea 2.2:** Añadir un botón de eliminación dentro de cada `TaskItem`.

### Fase 3: Gestión de Listas y Rendimiento
- **Tarea 3.1:** Implementar el Composable `TaskList` utilizando `LazyColumn`.
- **Tarea 3.2:** Configurar la clave única (`key`) en la lista para optimizar las recomposiciones.

### Fase 4: Entrada de Datos y Estado Global
- **Tarea 4.1:** Crear el Composable `AddTaskBar` con un `TextField` y un botón de "Añadir".
- **Tarea 4.2:** Implementar la lógica de estado en el contenedor principal (`TodoScreen`) usando `mutableStateListOf`.

### Fase 5: Pulido y Experiencia de Usuario
- **Tarea 5.1:** Añadir animaciones básicas al añadir/eliminar elementos.
- **Tarea 5.2:** Implementar un contador de tareas pendientes.

---

## Resultado Esperado
Al finalizar, contaremos con una aplicación funcional donde el usuario podrá:
1.  **Visualizar** una lista de tareas de forma fluida.
2.  **Agregar** nuevas tareas dinámicamente.
3.  **Marcar** tareas como completadas (cambiando su estilo visual).
4.  **Eliminar** tareas de la lista.
5.  **Persistencia Temporal:** Los datos se mantendrán durante la vida del Activity gracias al uso de `rememberSaveable`.
