package proxy;

public class ExcepcionAccesoDenegado extends RuntimeException {
    public ExcepcionAccesoDenegado(String mensaje) {
        super(mensaje);
    }
}
