package proxy;

public class Principal {
    public static void main(String[] args) {
        PoliticaAcceso politica = new PoliticaAcceso();
        RecursoDocumento recursoEstudiante =
                new ProxyDocumento("Manual de laboratorio", Rol.ESTUDIANTE, politica);

        System.out.println("=== Caso permitido ===");
        System.out.println(recursoEstudiante.leer("introduccion"));

        System.out.println("\n=== Reutilización posterior ===");
        System.out.println(recursoEstudiante.leer("indice"));

        System.out.println("\n=== Caso denegado ===");
        try {
            System.out.println(recursoEstudiante.leer("sala_servidores"));
        } catch (ExcepcionAccesoDenegado excepcion) {
            System.out.println(excepcion.getMessage());
        }

        System.out.println("\n=== Solicitud denegada sin crear el objeto real ===");
        RecursoDocumento recursoExterno =
                new ProxyDocumento("Expediente confidencial", Rol.ESTUDIANTE, politica);
        try {
            recursoExterno.leer("sala_servidores");
        } catch (ExcepcionAccesoDenegado excepcion) {
            System.out.println(excepcion.getMessage());
        }
        System.out.println("\nValidación: el primer recurso conserva una sola instancia real.");
    }
}
