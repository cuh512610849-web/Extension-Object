package ui;

import juego.BossRush;
import juego.Cazador;
import notificaciones.abstraccion.Notificacion;
import notificaciones.abstraccion.NotificacionBasica;
import notificaciones.abstraccion.NotificacionUrgente;
import notificaciones.canales.CanalConsola;
import notificaciones.canales.CanalCorreo;
import notificaciones.implementacion.CanalNotificacion;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n=================================");
            System.out.println("  PATRÓN BRIDGE: BOSS RUSH");
            System.out.println("=================================");
            System.out.println("1. Jugar Boss Rush");
            System.out.println("2. Probar las cuatro combinaciones Bridge");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            String opcion = entrada.nextLine().trim();

            switch (opcion) {
                case "1":
                    System.out.print("Nombre del cazador: ");
                    String nombre = entrada.nextLine().trim();
                    if (nombre.isEmpty()) {
                        nombre = "Cazador Anónimo";
                    }
                    new BossRush(entrada, new Cazador(nombre)).iniciar();
                    break;
                case "2":
                    demostrarCuatroCombinaciones();
                    break;
                case "3":
                    continuar = false;
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        entrada.close();
    }

    private static void demostrarCuatroCombinaciones() {
        CanalNotificacion consola = new CanalConsola();
        CanalNotificacion correo = new CanalCorreo("gremio-bravo@bossrush.local");

        Notificacion basicaConsola = new NotificacionBasica(consola);
        Notificacion basicaCorreo = new NotificacionBasica(correo);
        Notificacion urgenteConsola = new NotificacionUrgente(consola);
        Notificacion urgenteCorreo = new NotificacionUrgente(correo);

        System.out.println("\n=== DEMOSTRACIÓN DIRECTA DE LAS CUATRO COMBINACIONES ===");
        basicaConsola.enviar("Notificación básica enviada a la consola.");
        basicaCorreo.enviar("Notificación básica enviada por correo.");
        urgenteConsola.enviar("Notificación urgente enviada a la consola.");
        urgenteCorreo.enviar("Notificación urgente enviada por correo.");
    }
}
