# Patrón Bridge: notificaciones en un juego Boss Rush

## Problema y caso de uso

El proyecto es un juego Java jugable de principio a fin. Un cazador se enfrenta a tres jefes
consecutivos: el Centinela de Hierro, la Bruja del Eclipse y el Dragón del Último Amanecer.
El combate necesita mostrar informes normales, alertas urgentes y avisos del gremio por
diferentes medios. Si cada combinación se representara como una clase, aparecerían tipos
como `NotificacionUrgenteCorreo` o `NotificacionBasicaConsola`.

El patrón Bridge separa:

- **Abstracción:** `notificaciones.abstraccion.Notificacion`
- **Abstracciones refinadas:** `NotificacionBasica` y `NotificacionUrgente`
- **Implementador:** `notificaciones.implementacion.CanalNotificacion`
- **Implementadores concretos:** `notificaciones.canales.CanalConsola` y `CanalCorreo`

La abstracción conserva mediante composición una referencia protegida `CanalNotificacion`
y delega el envío técnico. Las variantes básicas y urgentes construyen el contenido y la
prioridad sin conocer clases concretas de canales. El canal puede cambiarse en ejecución
mediante `cambiarCanal(...)`, sin crear una clase especializada por pareja.

## Integración temática

- `NotificacionBasica + CanalConsola`: estado de bienvenida y golpes normales.
- `NotificacionBasica + CanalCorreo`: reportes de victoria y avisos de récord.
- `NotificacionUrgente + CanalConsola`: fases críticas y ataques definitivos.
- `NotificacionUrgente + CanalCorreo`: alertas críticas enviadas al gremio.

Las cuatro combinaciones pueden probarse desde el menú principal. El juego las usa durante
los combates, de modo que el puente se aprecia tanto en una demostración directa como en
la jugabilidad real.

## Evitar la explosión de clases

Sin Bridge, cada nueva prioridad debe multiplicarse por cada nuevo canal:
2 prioridades × 2 canales = 4 clases; con una tercera prioridad o canal aparecen 6 o 9.
Con Bridge, 2 clases de abstracción refinada y 2 implementadores pueden combinarse libremente
mediante composición, de forma lineal.

## Costo arquitectónico

La separación introduce interfaces, delegación y más paquetes/objetos. En un sistema mínimo
que siempre usa un único formato de salida ese costo es innecesario y reduce la lectura
directa. También exige que el equipo acuerde contratos claros y evite añadir lógica de canal
a las abstracciones. En Boss Rush el costo se justifica porque prioridad y medio varían,
cambian de forma independiente y deben probarse por separado.

## Estructura de carpetas

```text
src/main/java/
  notificaciones/
    abstraccion/
      Notificacion.java
      NotificacionBasica.java
      NotificacionUrgente.java
    implementacion/
      CanalNotificacion.java
    canales/
      CanalConsola.java
      CanalCorreo.java
  juego/
    Cazador.java
    Jefe.java
    BossRush.java
  ui/
    Principal.java
src/test/java/notificaciones/
  NotificacionBridgeTest.java
docs/
  flujo_agentico.md
  uml/
    diagrama_clases_bridge.svg
    diagrama_secuencia_bridge.svg
pom.xml
```

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.8 o superior.
- Consola compatible con entrada estándar.

## Compilar, probar y ejecutar

Desde la raíz del proyecto:

```powershell
mvn clean test
mvn clean package
java -jar target\gof-bridge-1.0.0.jar
```

## Uso del programa

Al iniciar se presenta un menú:

1. Jugar el Boss Rush introduciendo el nombre del cazador.
2. Ejecutar directamente las cuatro combinaciones básicas/urgentes con consola/correo.
3. Salir.

Durante el combate se elige ataque normal, ataque especial o poción. El especial requiere
100 de energía. Los jefes pueden entrar en fase crítica y usar ataques definitivos. Al
terminar aparece el resultado de victoria o derrota y los reportes temáticos correspondientes.

Los canales de correo son simulados mediante salida explícita en consola, sin dependencias
externas ni credenciales; muestran el destinatario y el mensaje del gremio.
