
public class Grafo {

    private Sala[] salas;
    private int cantidadSalas;

    public Grafo(int capacidad) {
        salas = new Sala[capacidad];
        cantidadSalas = 0;
    }

    public void agregarSala(Sala nuevaSala) {
        if (cantidadSalas < salas.length) {
            salas[cantidadSalas] = nuevaSala;
            cantidadSalas++;
            System.out.println("Sala agregada: " + nuevaSala.getNombre());
        } else {
            System.out.println("No hay espacio para mas salas.");
        }
    }

    public Sala buscarSala(String nombre) {
        for (int i = 0; i < cantidadSalas; i++) {
            if (salas[i].getNombre().equalsIgnoreCase(nombre)) {
                return salas[i];
            }
        }
        return null;
    }

    public void conectarSalas(String nombre1, String nombre2) {
        Sala sala1 = buscarSala(nombre1);
        Sala sala2 = buscarSala(nombre2);

        if (sala1 != null && sala2 != null && sala1 != sala2) {
            sala1.agregarConexion(new Conexion(sala2));
            sala2.agregarConexion(new Conexion(sala1));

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

        cola.encolar(inicio);
        visitadas[obtenerIndice(inicio)] = true;

        boolean encontrado = false;

        while (!cola.estaVacia()) {

            Sala actual = cola.desencolar();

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

            actual = anteriores[obtenerIndice(actual)];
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
