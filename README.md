# Patrón Flyweight: Boss Rush

## Problema y caso de uso

La arena del Boss Rush muestra muchos pilares, antorchas, runas y pinchos. También puede
mostrar lluvias de proyectiles o elementos decorativos para varios jefes. Cada repetición
no necesita copiar todos los datos de tipo, símbolo, color, peso o comportamiento; solo
necesita su posición y si está activa. Crear un objeto completo por coordenada aumenta
innecesariamente la memoria y duplica datos idénticos.

El juego conserva su recorrido completo: un cazador combate contra el Centinela de Hierro,
la Bruja del Eclipse y el Dragón del Último Amanecer. El Flyweight se muestra al comenzar
cada jefe, al entrar en fase crítica y en una demostración directa desde el menú.

## Patrón Flyweight aplicado

- **Cliente/Arena:** `juego.BossRush` y `contexto.DemostracionFlyweight`.
- **Interfaz Flyweight:** `flyweight.ElementoArena`.
- **Flyweight concreto:** `flyweight.TipoElementoArena`.
- **Fábrica:** `fabrica.FabricaElementosArena`.
- **Contexto:** `contexto.InstanciaElemento`.

`ElementoArena` recibe en `renderizar(x, y, activo)` la información que cambia por
ubicación. `TipoElementoArena` guarda solamente datos compartidos e inmutables: tipo,
símbolo, color, peso base y comportamiento base.

## Estado intrínseco y estado extrínseco

**Intrínseco:** compartido por muchas referencias y definido por clave. Ejemplos:
Pilar/`|||`/GRIS/bloqueaMovimiento, Antorcha/`*`/FUEGO/proyectaCalor,
Runa/`◇`/MAGENTA/emiteArcano y Pinchos/`/\\`/ROJO/infligeDano.

**Extrínseco:** pertenece a una ubicación concreta y no se guarda en `TipoElementoArena`.
Ejemplos: coordenadas `x`, `y` y estado activo/inactivo. `InstanciaElemento` conserva esos
datos y delega el dibujo al tipo compartido.

Esta separación permite 24 ubicaciones de escenario con solo 4 objetos únicos. El programa
también muestra los `identityHashCode` y el contador de objetos únicos.

## Fábrica con caché

`FabricaElementosArena` contiene `Map<String, ElementoArena> cache`.
Cuando se pide una clave conocida:

1. Si existe, devuelve exactamente la misma referencia y aumenta referencias reutilizadas.
2. Si no existe, crea un `TipoElementoArena`, lo guarda en caché y lo devuelve.

Los contadores observables son `obtenerConteoInstanciasUnicas()` y
`obtenerReferenciasReutilizadas()`. En la demostración se crean 24 contextos y la caché
permanece en 4 instancias únicas.

## Limitación y costo

Flyweight aporta ahorro real solo con gran número de elementos repetidos. Incrementa la
complejidad estructural, obliga a que el estado intrínseco sea inmutable y exige pasar
coordenadas y estado temporal a cada operación. También puede dificultar el diagnóstico si
el contexto no queda encapsulado. Aquí se limita a datos visuales y de arena, mientras que
el daño y las reglas del combate conservan sus responsabilidades normales.

## Funciones existentes conservadas

Además del Flyweight, el proyecto conserva la mecánica completa de combate y la demostración
de Bridge utilizada por las notificaciones. El jugador dispone de ataques normales,
especiales, pociones, fases críticas y ataques definitivos.

## Estructura de carpetas

```text
src/main/java/
  flyweight/
    ElementoArena.java
    TipoElementoArena.java
  fabrica/
    FabricaElementosArena.java
  contexto/
    InstanciaElemento.java
    DemostracionFlyweight.java
  juego/
    Cazador.java
    Jefe.java
    BossRush.java
  ui/
    Principal.java
  notificaciones/
    abstraccion/
    implementacion/
    canales/
src/test/java/flyweight/
  FabricaElementosArenaTest.java
docs/
  flujo_agentico.md
  uml/
    diagrama_clases_flyweight.svg
    diagrama_secuencia_flyweight.svg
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
java -jar target\gof-flyweight-1.0.0.jar
```

También puede ejecutarse después de compilar:

```powershell
java -cp target\gof-flyweight-1.0.0.jar ui.Principal
```

## Uso del programa

Al iniciar aparece un menú:

1. Jugar el Boss Rush. Introduce el nombre del cazador y derrota a los tres jefes.
2. Ejecutar la lluvia directa de 24 elementos con 4 tipos compartidos.
3. Revisar la demostración existente de notificaciones Bridge.
4. Salir.

Estrategia jugable: usa ataque normal hasta obtener 100 de energía, usa ataque especial
para infligir 38 de daño y usa poción cuando puedas curarte. Los jefes infligen daño
durante los turnos y pueden realizar ataques definitivos en su fase final.
