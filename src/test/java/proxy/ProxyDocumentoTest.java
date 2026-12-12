package proxy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProxyDocumentoTest {
    private final PoliticaAcceso politica = new PoliticaAcceso();

    @Test
    void creaElRealSoloDespuesDeAutorizarUnaLectura() {
        ProxyDocumento proxy = new ProxyDocumento("Manual", Rol.ESTUDIANTE, politica);
        assertFalse(proxy.estaCargado());
        assertEquals("Contenido de \"Manual\": sección introduccion",
                proxy.leer("introduccion"));
        assertTrue(proxy.estaCargado());
        assertEquals(1, proxy.obtenerCreacionesReales());
    }

    @Test
    void reutilizaElMismoRecursoReal() {
        ProxyDocumento proxy = new ProxyDocumento("Manual", Rol.DOCENTE, politica);
        proxy.leer("introduccion");
        proxy.leer("indice");
        assertEquals(1, proxy.obtenerCreacionesReales());
        assertTrue(proxy.estaCargado());
    }

    @Test
    void rechazaSinCargarElRecursoReal() {
        ProxyDocumento proxy =
                new ProxyDocumento("Confidencial", Rol.ESTUDIANTE, politica);
        assertThrows(ExcepcionAccesoDenegado.class,
                () -> proxy.leer("sala_servidores"));
        assertFalse(proxy.estaCargado());
    }

    @Test
    void elAdministradorPuedeLeerSeccionesProtegidas() {
        ProxyDocumento proxy =
                new ProxyDocumento("Manual", Rol.ADMINISTRADOR, politica);
        assertTrue(proxy.leer("sala_servidores").contains("sala_servidores"));
    }
}
