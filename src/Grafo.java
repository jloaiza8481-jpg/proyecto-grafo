public class Grafo {

    private Sala[] salas;
    private int cantidadSalas;

    public Grafo(int capacidad) {
        salas = new Sala[capacidad];
        cantidadSalas = 0;
    }

    public void agregarSala(Sala nuevaSala) {
        if (nuevaSala == null) {
            System.out.println("No se puede agregar una sala nula.");
            return;
        }

        if (cantidadSalas < salas.length) {
            salas[cantidadSalas] = nuevaSala;
            cantidadSalas++;
            System.out.println("Sala agregada: " + nuevaSala.getNombre());
        } else {
            System.out.println("No hay espacio para mas salas.");
        }
    }

    public Sala buscarSala(String nombre) {
        if (nombre == null) {
            return null;
        }

        for (int i = 0; i < cantidadSalas; i++) {
            if (salas[i].getNombre().equalsIgnoreCase(nombre)) {
                return salas[i];
            }
        }
        return null;
    }

    private boolean existeConexion(Sala origen, Sala destino) {
        Conexion actual = origen.getPrimeraConexion();
        while (actual != null) {
            if (actual.getDestino() == destino) {
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public void conectarSalas(String nombre1, String nombre2) {
        Sala sala1 = buscarSala(nombre1);
        Sala sala2 = buscarSala(nombre2);

        if (sala1 != null && sala2 != null && sala1 != sala2) {
            if (!existeConexion(sala1, sala2)) {
                sala1.agregarConexion(new Conexion(sala2));
            }
            if (!existeConexion(sala2, sala1)) {
                sala2.agregarConexion(new Conexion(sala1));
            }

            System.out.println("Puerta conectada entre "
                    + nombre1 + " y " + nombre2);
        } else {
            System.out.println("No se pudieron conectar las salas.");
        }
    }

    public int getCantidadSalas() {
        return cantidadSalas;
    }

    private int obtenerIndice(Sala sala) {
        for (int i = 0; i < cantidadSalas; i++) {
            if (salas[i] == sala) {
                return i;
            }
        }
        return -1;
    }

    public void buscarRutaBFS(String nombreInicio, String nombreDestino) {

        Sala inicio = buscarSala(nombreInicio);
        Sala destino = buscarSala(nombreDestino);

        if (inicio == null || destino == null) {
            System.out.println("Una de las salas no existe.");
            return;
        }

        boolean[] visitadas = new boolean[cantidadSalas];
        Sala[] anteriores = new Sala[cantidadSalas];

        Cola cola = new Cola(cantidadSalas);

        int inicioIdx = obtenerIndice(inicio);
        if (inicioIdx == -1) {
            return;
        }

        cola.encolar(inicio);
        visitadas[inicioIdx] = true;

        boolean encontrado = false;

        while (!cola.estaVacia()) {

            Sala actual = cola.desencolar();
            if (actual == null) {
                continue;
            }

            if (actual == destino) {
                encontrado = true;
                break;
            }

            Conexion conexion = actual.getPrimeraConexion();

            while (conexion != null) {

                Sala vecina = conexion.getDestino();
                int indice = obtenerIndice(vecina);

                if (indice != -1 && !visitadas[indice]) {
                    visitadas[indice] = true;
                    anteriores[indice] = actual;
                    cola.encolar(vecina);
                }

                conexion = conexion.getSiguiente();
            }
        }

        if (!encontrado) {
            System.out.println("No existe un camino hacia la salida.");
            return;
        }

        Sala[] camino = new Sala[cantidadSalas];
        int longitud = 0;

        Sala actual = destino;

        while (actual != null) {
            camino[longitud] = actual;
            longitud++;

            if (actual == inicio) {
                break;
            }

            int idxActual = obtenerIndice(actual);
            if (idxActual == -1) {
                break;
            }

            actual = anteriores[idxActual];
        }

        System.out.println("\nCAMINO ENCONTRADO CON BFS:");

        for (int i = longitud - 1; i >= 0; i--) {
            System.out.print(camino[i].getNombre());

            if (i > 0) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
    }
}