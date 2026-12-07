public class Sala {

    private String nombre;
    private String descripcion;
    private Conexion primeraConexion;
    private boolean esSalida;
    private boolean tieneAcertijo;
    private boolean acertijoResuelto;
    private String acertijo;
    private String respuestaCorrecta;

    public Sala(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.primeraConexion = null;
        this.esSalida = false;
        this.tieneAcertijo = false;
        this.acertijoResuelto = true;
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

    public void configurarSalida(boolean esSalida) {
        this.esSalida = esSalida;
    }

    public boolean esSalida() {
        return esSalida;
    }

    public void configurarAcertijo(String acertijo, String respuestaCorrecta) {
        this.tieneAcertijo = true;
        this.acertijoResuelto = false;
        this.acertijo = acertijo;
        this.respuestaCorrecta = respuestaCorrecta.toLowerCase().trim();
    }

    public boolean tieneAcertijoPendiente() {
        return tieneAcertijo && !acertijoResuelto;
    }

    public String getAcertijo() {
        return acertijo;
    }

    public boolean resolverAcertijo(String intento) {
        if (intento != null && intento.toLowerCase().trim().equals(respuestaCorrecta)) {
            this.acertijoResuelto = true;
            return true;
        }
        return false;
    }

    public int mostrarConexiones() {
        int contador = 0;
        Conexion actual = primeraConexion;
        while (actual != null) {
            contador++;
            System.out.println("  " + contador + ". " + actual.getDestino().getNombre());
            actual = actual.getSiguiente();
        }
        return contador;
    }

    public Sala obtenerConexionPorIndice(int indice) {
        int contador = 0;
        Conexion actual = primeraConexion;
        while (actual != null) {
            contador++;
            if (contador == indice) {
                return actual.getDestino();
            }
            actual = actual.getSiguiente();
        }
        return null;
    }
}