import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 6 salas con temática de Apocalipsis Zombie (cumple mínimo 5)
        Sala hospital = new Sala(
                "Hospital",
                "Un hospital abandonado con camillas volcadas, luces parpadeantes y zombis golpeando las puertas."
        );
        Sala comisaria = new Sala(
                "Comisaría",
                "Una comisaría fortificada a medias donde quedan pocas municiones y notas de evacuación."
        );
        Sala supermercado = new Sala(
                "Supermercado",
                "Pasillos saqueados entre sombras y latas tiradas; un lugar peligroso pero con rutas clave."
        );
        Sala tunelMetro = new Sala(
                "Túnel del Metro",
                "Oscuro y húmedo, con rieles oxidados y un eco constante de infectados avanzando."
        );
        Sala laboratorio = new Sala(
                "Laboratorio",
                "Un laboratorio donde investigaban el virus; un panel bloquea el paso hacia la zona segura."
        );
        Sala refugio = new Sala(
                "Refugio",
                "El refugio militar asegurado con rejas y luces de rescate. ¡Has escapado del brote!"
        );

        refugio.configurarSalida(true);

        // Al menos 2 salas con acertijos para avanzar
        comisaria.configurarAcertijo(
                "En la radio policial suena un código de emergencia en binario: 0110. ¿Qué número decimal es?",
                "6"
        );
        laboratorio.configurarAcertijo(
                "Nota del científico: 'Tengo llaves pero no abro puertas, tengo espacio pero no ocupo lugar. ¿Qué soy?'",
                "teclado"
        );

        Grafo grafo = new Grafo(6);
        grafo.agregarSala(hospital);
        grafo.agregarSala(comisaria);
        grafo.agregarSala(supermercado);
        grafo.agregarSala(tunelMetro);
        grafo.agregarSala(laboratorio);
        grafo.agregarSala(refugio);

        // Conexiones del grafo no dirigido (con los nombres exactos de las salas)
        grafo.conectarSalas("Hospital", "Comisaría");
        grafo.conectarSalas("Hospital", "Supermercado");
        grafo.conectarSalas("Comisaría", "Laboratorio");
        grafo.conectarSalas("Supermercado", "Túnel del Metro");
        grafo.conectarSalas("Túnel del Metro", "Laboratorio");
        grafo.conectarSalas("Laboratorio", "Refugio");

        Sala salaActual = hospital;

        System.out.println("==========================================");
        System.out.println("     ESCAPE ROOM: APOCALIPSIS ZOMBI");
        System.out.println("==========================================");
        System.out.println("Objetivo: Llega desde el Hospital hasta el Refugio.");

        while (!salaActual.esSalida()) {
            System.out.println("\n------------------------------------------");
            System.out.println("SALA ACTUAL: " + salaActual.getNombre());
            System.out.println("Descripción: " + salaActual.getDescripcion());

            if (salaActual.tieneAcertijoPendiente()) {
                System.out.println("\n[ACERTIJO PARA AVANZAR]");
                System.out.println(salaActual.getAcertijo());
                System.out.print("Tu respuesta: ");
                String respuesta = scanner.nextLine();

                if (salaActual.resolverAcertijo(respuesta)) {
                    System.out.println("¡Correcto! Acertijo resuelto, ya puedes moverte.");
                } else {
                    System.out.println("Respuesta incorrecta. Inténtalo de nuevo para continuar.");
                    continue;
                }
            }

            System.out.println("\nPuertas disponibles:");
            int totalPuertas = salaActual.mostrarConexiones();
            System.out.println("  0. Pedir ruta sugerida hacia el Refugio (BFS)");
            System.out.print("Elige una opción: ");

            int opcion;
            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número válido.");
                continue;
            }

            if (opcion == 0) {
                grafo.buscarRutaBFS(salaActual.getNombre(), "Refugio");
            } else if (opcion >= 1 && opcion <= totalPuertas) {
                Sala siguiente = salaActual.obtenerConexionPorIndice(opcion);
                if (siguiente != null) {
                    salaActual = siguiente;
                }
            } else {
                System.out.println("Opción fuera de rango.");
            }
        }

        System.out.println("\n==========================================");
        System.out.println("SALA ACTUAL: " + salaActual.getNombre());
        System.out.println(salaActual.getDescripcion());
        System.out.println("¡FELICIDADES, LOGRASTE ESCAPAR!");
        System.out.println("==========================================");

        scanner.close();
    }
}