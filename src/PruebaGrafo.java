
public class PruebaGrafo {

    public static void main(String[] args) {

        Grafo grafo = new Grafo(6);

        grafo.agregarSala(new Sala("Hospital", "Hospital abandonado."));
        grafo.agregarSala(new Sala("Comisaria", "Comisaria abandonada."));
        grafo.agregarSala(new Sala("Supermercado", "Supermercado saqueado."));
        grafo.agregarSala(new Sala("Laboratorio", "Laboratorio secreto."));
        grafo.agregarSala(new Sala("Refugio", "Refugio militar."));
        grafo.agregarSala(new Sala("Bunker", "Bunker aislado."));

        grafo.conectarSalas("Hospital", "Comisaria");
        grafo.conectarSalas("Hospital", "Supermercado");
        grafo.conectarSalas("Comisaria", "Laboratorio");
        grafo.conectarSalas("Laboratorio", "Refugio");

        System.out.println("\n===== PRUEBA 1: RUTA EXISTENTE =====");
        grafo.buscarRutaBFS("Hospital", "Refugio");

        System.out.println("\n===== PRUEBA 2: CONEXION INVERSA =====");
        grafo.buscarRutaBFS("Refugio", "Hospital");

        System.out.println("\n===== PRUEBA 3: SALA SIN CONEXION =====");
        grafo.buscarRutaBFS("Hospital", "Bunker");

        System.out.println("\n===== PRUEBA 4: SALA INEXISTENTE =====");
        grafo.buscarRutaBFS("Hospital", "Ciudad");

        System.out.println("\n===== PRUEBA 5: MISMA SALA =====");
        grafo.buscarRutaBFS("Hospital", "Hospital");

    }
}
