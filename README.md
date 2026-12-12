# Patrón Extension Object: Boss Rush

## Problema y caso de uso

El Boss Rush necesita documentos y registros que conservan un contrato principal, pero no
todos requieren las mismas capacidades opcionales. Por ejemplo, un expediente de jefe puede
exportarse al sistema, mientras que un registro de combate puede exportarse e imprimirse.
Obligar a todas las clases base a implementar `exportar`, `imprimir` y futuras operaciones
convertiría el contrato en una jerarquía inflada.

Este proyecto aplica **Extension Object** a dos superficies:

- Un caso de uso independiente con `ExpedienteJefe` y `RegistroCombate`.
- El Boss Rush jugable, donde cada combate consulta extensiones `Exportable` e `Imprimible`.

El cliente puede solicitar una capacidad por su tipo Java y recibir `Optional<T>`. Si existe,
la usa; si no existe, muestra explícitamente que la extensión no está disponible.

## Patrón aplicado

Roles principales:

- Objeto Base Extensible: `base.ObjetoBaseExtensible`.
- Contrato principal: `base.DocumentoRegistro`.
- Objetos concretos: `base.ExpedienteJefe` y `base.RegistroCombate`.
- Tipo común de extensión: las interfaces `extensiones.Exportable` e `extensiones.Imprimible`.
- Extensiones independientes: `extensiones.DocumentoSistema` e `extensiones.InformeRecompensa`.
- Cliente: `cliente.DemostracionExtensionObject` y `juego.BossRush`.

Los objetos registran capacidades así:

```java
registro.registrarExtension(Exportable.class,
    new InformeRecompensa("Victoria confirmada"));

registro.obtenerExtension(Exportable.class).ifPresentOrElse(
    extension -> System.out.println(extension.exportar()),
    () -> System.out.println("Extensión no disponible."));
```

Para agregar una nueva capacidad se crean una interfaz propia y una implementación separada,
y luego se registra con `registrarExtension(Tipo.class, extension)`. No es necesario modificar
el contrato principal ni todas las clases base.

## Diferencia con Decorator

**Decorator** envuelve un objeto para ampliar su comportamiento conservando normalmente la
misma interfaz principal. Los decoradores forman una cadena alrededor del componente.

**Extension Object** mantiene al objeto base independiente y registra capacidades opcionales
consultables por tipo. Cada extensión puede tener una interfaz propia y puede estar presente
o ausente sin cambiar la clase base ni envolver al objeto.

## Mecánica conservada

Además de Extension Object, el proyecto conserva:

- El recorrido completo de Boss Rush: tres jefes, vida, energía, pociones y victoria o derrota.
- El patrón Flyweight existente para los elementos visuales de la arena.
- El patrón Bridge existente para las notificaciones y sus canales.

Durante un combate aparece la opción 4 para consultar el registro. Puede encontrar
`Exportable`, puede encontrar `Imprimible` en jefes específicos o puede recibir el mensaje
claro de que una extensión no está presente.

## Estructura de carpetas

```text
src/main/java/
  base/
    ObjetoBaseExtensible.java
    DocumentoRegistro.java
    ExpedienteJefe.java
    RegistroCombate.java
  extensiones/
    Exportable.java
    Imprimible.java
    DocumentoSistema.java
    InformeRecompensa.java
  cliente/
    DemostracionExtensionObject.java
  juego/
    Cazador.java
    Jefe.java
    BossRush.java
  ui/
    Principal.java
  flyweight/
  fabrica/
  contexto/
  notificaciones/
src/test/java/
  extensiones/
  flyweight/
docs/
  flujo_agentico.md
  uml/
    diagrama_clases_extension_object.svg
    diagrama_secuencia_extension_object.svg
pom.xml
README.md
```

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.8 o superior.
- Consola compatible con entrada estándar.

## Compilar y probar

Desde la raíz del proyecto:

```powershell
mvn clean test
mvn clean package
```

## Ejecutar

```powershell
java -jar target\extension-object-boss-rush-1.0.0.jar
```

Si Maven compila con otro nombre en `target`, puede ejecutarse directamente:

```powershell
java -cp target\extension-object-boss-rush-1.0.0.jar ui.Principal
```

## Uso del programa

Al iniciar aparece el menú principal:

1. Jugar Boss Rush.
2. Ejecutar la demostración del patrón Flyweight.
3. Probar las combinaciones del patrón Bridge.
4. Ejecutar el caso de uso directo de Extension Object.
5. Salir.

En combate existen cuatro acciones:

1. Ataque normal.
2. Ataque especial, disponible al alcanzar 100 de energía.
3. Usar poción.
4. Consultar extensiones disponibles o ausentes del registro.
