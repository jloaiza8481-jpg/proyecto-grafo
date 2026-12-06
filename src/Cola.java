
public class Cola {

    private Sala[] elementos;
    private int frente;
    private int fin;
    private int cantidad;

    public Cola(int capacidad) {
        elementos = new Sala[capacidad];
        frente = 0;
        fin = 0;
        cantidad = 0;
    }

    // Agregar una sala a la cola
    public void encolar(Sala sala) {
        if (cantidad < elementos.length) {
            elementos[fin] = sala;
            fin = (fin + 1) % elementos.length;
            cantidad++;
        }
    }

    // Retirar una sala de la cola
    public Sala desencolar() {
        if (estaVacia()) {
            return null;
        }

        Sala sala = elementos[frente];
        frente = (frente + 1) % elementos.length;
        cantidad--;

        return sala;
    }

    // Comprobar si la cola esta vacia
    public boolean estaVacia() {
        return cantidad == 0;
    }
}
