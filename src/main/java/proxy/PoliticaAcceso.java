package proxy;

public class PoliticaAcceso {
    public boolean puedeLeer(Rol rol, String seccion) {
        if (rol == Rol.ADMINISTRADOR) {
            return true;
        }
        if (rol == Rol.DOCENTE) {
            return !"sala_servidores".equalsIgnoreCase(seccion);
        }
        return "introduccion".equalsIgnoreCase(seccion)
                || "indice".equalsIgnoreCase(seccion);
    }
}
