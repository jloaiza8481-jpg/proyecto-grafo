
public class Sala {

    private String nombre;
    private String descripcion;
    private Conexion primeraConexion;

    public Sala(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.primeraConexion = null;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Conexion getPrimeraConexion() {
        return primeraConexion;
    }

    public void agregarConexion(Conexion nuevaConexion) {
        if (nuevaConexion == null) {
            return;
        }

        if (primeraConexion == null) {
            primeraConexion = nuevaConexion;
        } else {
            Conexion actual = primeraConexion;

            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }

            actual.setSiguiente(nuevaConexion);
        }
    }
}