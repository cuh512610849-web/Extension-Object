package proxy;

public class RecursoReal implements RecursoDocumento {
    private final String nombreDocumento;

    public RecursoReal(String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
        simularCargaCostosa();
    }

    private void simularCargaCostosa() {
        System.out.println("  [REAL] Cargando el documento costoso \"" + nombreDocumento
                + "\" desde el almacenamiento...");
    }

    @Override
    public String leer(String seccion) {
        System.out.println("  [REAL] Leyendo la sección \"" + seccion + "\".");
        return "Contenido de \"" + nombreDocumento + "\": sección " + seccion;
    }
}
