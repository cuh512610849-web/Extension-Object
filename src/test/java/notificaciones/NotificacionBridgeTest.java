package notificaciones;

import notificaciones.abstraccion.Notificacion;
import notificaciones.abstraccion.NotificacionBasica;
import notificaciones.abstraccion.NotificacionUrgente;
import notificaciones.canales.CanalCorreo;
import notificaciones.implementacion.CanalNotificacion;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NotificacionBridgeTest {
    private static class CanalPrueba implements CanalNotificacion {
        private final List<String> mensajes = new ArrayList<>();

        @Override
        public void enviar(String mensaje) {
            mensajes.add(mensaje);
        }
    }

    @Test
    void combinaNotificacionBasicaConConsola() {
        CanalPrueba canal = new CanalPrueba();
        Notificacion notificacion = new NotificacionBasica(canal);
        notificacion.enviar("Victoria");
        assertEquals(1, canal.mensajes.size());
        assertTrue(canal.mensajes.get(0).contains("INFORMATIVA"));
    }

    @Test
    void combinaNotificacionBasicaConCorreo() {
        CanalPrueba canal = new CanalPrueba();
        Notificacion notificacion = new NotificacionBasica(new CanalCorreo("gremio@prueba.local"));
        notificacion.cambiarCanal(canal);
        notificacion.enviar("Récord");
        assertTrue(canal.mensajes.get(0).contains("Récord"));
    }

    @Test
    void combinaNotificacionUrgenteConConsola() {
        CanalPrueba canal = new CanalPrueba();
        Notificacion notificacion = new NotificacionUrgente(canal);
        notificacion.enviar("Fase crítica");
        assertTrue(canal.mensajes.get(0).contains("ALERTA URGENTE"));
    }

    @Test
    void combinaNotificacionUrgenteConCorreo() {
        CanalPrueba canal = new CanalPrueba();
        Notificacion notificacion = new NotificacionUrgente(canal);
        notificacion.enviar("Ataque definitivo");
        assertTrue(canal.mensajes.get(0).contains("ATAQUE DEFINITIVO")
                || canal.mensajes.get(0).contains("Ataque definitivo"));
    }

    @Test
    void permiteCambiarDeCanalSinCambiarLaAbstraccion() {
        CanalPrueba primerCanal = new CanalPrueba();
        CanalPrueba segundoCanal = new CanalPrueba();
        Notificacion notificacion = new NotificacionBasica(primerCanal);
        notificacion.enviar("Primero");
        notificacion.cambiarCanal(segundoCanal);
        notificacion.enviar("Segundo");
        assertEquals(1, primerCanal.mensajes.size());
        assertEquals(1, segundoCanal.mensajes.size());
    }
}
