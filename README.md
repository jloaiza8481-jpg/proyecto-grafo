# proyecto-grafo

Escape Room textual en Java usando grafos (temática apocalipsis zombie) — Estructura de Datos.

## Bitácora

### Persona 1 — Juan Loaiza
Se creó el repositorio proyecto-grafo en GitHub junto con su archivo .gitignore y el README.md inicial, estableciendo la base del proyecto y trabajando sobre la rama principal (main).

Se implementaron las clases Sala y Conexion para representar cada sala con su nombre, descripción y una lista enlazada de conexiones mediante primeraConexion y siguiente, además de la clase Grafo con un arreglo propio de Sala y los métodos agregarSala, buscarSala, existeConexion y conectarSalas de forma bidireccional para el grafo no dirigido, junto con las pruebas iniciales en PruebaGrafo.java y el ejemplo inicial en Main.java.

### Persona 2 — Luis Azpurua
Se creó su rama personal a partir del proyecto y luego se realizó su unión (merge) hacia la rama principal.

Se implementó la clase Cola desde cero usando un arreglo circular (elementos, frente, fin y cantidad) con los métodos encolar, desencolar y estaVacia sin emplear colecciones de Java, y se desarrolló el algoritmo buscarRutaBFS dentro de Grafo utilizando arreglos auxiliares (visitadas, anteriores y camino) para recorrer el grafo en anchura y reconstruir el camino más corto en cantidad de salas entre una sala de inicio y una de destino.

### Persona 3 — Santiago Benítez
Se aceptó la invitación al repositorio proyecto-grafo, se clonó en Visual Studio Code y se creó la rama personal feature-persona-3-santiago.

Se amplió Sala.java para incorporar la marca de sala de escape (esSalida), el manejo de acertijos con validación de respuestas (configurarAcertijo, tieneAcertijoPendiente y resolverAcertijo) y la consulta y selección de puertas (mostrarConexiones y obtenerConexionPorIndice).

Asimismo, se reemplazó y amplió Main.java para ofrecer el Escape Room jugable por consola con temática de apocalipsis zombie (Hospital, Comisaría, Supermercado, Túnel del Metro, Laboratorio y Refugio), al menos dos acertijos obligatorios para avanzar (en Comisaría y Laboratorio), el menú interactivo mediante Scanner, la opción para consultar la ruta sugerida con BFS y la condición de victoria al llegar al Refugio, realizando las pruebas de compilación con codificación UTF-8, actualizando el README.md con esta bitácora y subiéndose los cambios a la rama feature-persona-3-santiago y uniéndose a main antes de la entrega y la defensa en video.