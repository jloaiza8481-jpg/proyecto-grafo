
public class Main {

    public static void main(String[] args) {

        Grafo grafo = new Grafo(5);

        Sala hospital = new Sala(
                "Hospital",
                "Un hospital abandonado lleno de zombies."
        );

        Sala comisaria = new Sala(
                "Comisaria",
                "Una comisaria donde quedan pocas municiones."
        );

        Sala supermercado = new Sala(
                "Supermercado",
                "Un supermercado saqueado por los supervivientes."
        );

        Sala laboratorio = new Sala(
                "Laboratorio",
                "Un laboratorio donde investigaban el virus."
        );

        Sala refugio = new Sala(
                "Refugio",
                "El refugio militar donde puedes escapar."
        );

        grafo.agregarSala(hospital);
        grafo.agregarSala(comisaria);
        grafo.agregarSala(supermercado);
        grafo.agregarSala(laboratorio);
        grafo.agregarSala(refugio);

        grafo.conectarSalas("Hospital", "Comisaria");
        grafo.conectarSalas("Hospital", "Supermercado");
        grafo.conectarSalas("Comisaria", "Laboratorio");
        grafo.conectarSalas("Supermercado", "Laboratorio");
        grafo.conectarSalas("Laboratorio", "Refugio");

        System.out.println("\nBUSQUEDA DE RUTA:");
        grafo.buscarRutaBFS("Hospital", "Refugio");
    }
}
