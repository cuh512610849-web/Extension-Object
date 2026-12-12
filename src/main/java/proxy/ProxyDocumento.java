package proxy;

public class ProxyDocumento implements RecursoDocumento {
    private final String nombreDocumento;
    private final Rol rol;
    private final PoliticaAcceso politica;
    private RecursoReal recursoReal;

    public ProxyDocumento(String nombreDocumento, Rol rol, PoliticaAcceso politica) {
        this.nombreDocumento = nombreDocumento;
        this.rol = rol;
        this.politica = politica;
    }

    @Override
    public String leer(String seccion) {
        System.out.println("[PROXY] Solicitud: rol=" + rol + ", sección=" + seccion);
        if (!politica.puedeLeer(rol, seccion)) {
            throw new ExcepcionAccesoDenegado(
                    "Acceso denegado: el rol " + rol + " no puede leer \"" + seccion + "\".");
        }
        if (recursoReal == null) {
            System.out.println("[PROXY] Autorizado: creando el recurso real por primera vez.");
            recursoReal = new RecursoReal(nombreDocumento);
        } else {
            System.out.println("[PROXY] Reutilizando el recurso real ya cargado.");
        }
        return recursoReal.leer(seccion);
    }

    public boolean estaCargado() {
        return recursoReal != null;
    }

    public int obtenerCreacionesReales() {
        return estaCargado() ? 1 : 0;
    }
}
