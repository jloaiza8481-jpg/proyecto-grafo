
public class Conexion {

    private Sala destino;
    private Conexion siguiente;

    public Conexion(Sala destino) {
        this.destino = destino;
        this.siguiente = null;
    }

    public Sala getDestino() {
        return destino;
    }

    public Conexion getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Conexion siguiente) {
        this.siguiente = siguiente;
    }

}
