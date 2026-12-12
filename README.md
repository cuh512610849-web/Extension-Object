# Patrón Proxy: acceso controlado a un documento costoso

## Problema

Un sistema de soporte para laboratorios necesita proteger documentos con secciones de
distintos niveles de autorización. Cargar el documento real puede consumir tiempo o
recursos, por lo que no debe construirse hasta que una lectura sea autorizada.

## Caso de uso

`RecursoDocumento` define la operación común `leer(seccion)`. El cliente usa siempre esa
interfaz. `ProxyDocumento` consulta `PoliticaAcceso`, rechaza solicitudes denegadas y
solo crea `RecursoReal` después de autorizar la primera lectura. Las lecturas posteriores
reutilizan el mismo objeto real.

La demostración incluye una solicitud permitida, una denegada, carga diferida y
reutilización. También se muestra el acceso administrativo a una sección protegida.

## Patrón aplicado

Se implementó el patrón estructural **Proxy**. El proxy centraliza la autorización, la
carga diferida y la reutilización. Así, el cliente no conoce el control ni el costo del
recurso real. El objeto real solo entrega contenido.

La capa adicional añade una pequeña comprobación y memoria por solicitud. Una política
mal definida tiene costo: reglas demasiado restrictivas bloquean operaciones válidas;
reglas demasiado amplias pueden exponer información protegida. Por eso la política está
centralizada y cubierta por pruebas.

## Estructura

```text
src/main/java/proxy/
  Principal.java
  RecursoDocumento.java
  RecursoReal.java
  ProxyDocumento.java
  PoliticaAcceso.java
  Rol.java
  ExcepcionAccesoDenegado.java
src/test/java/proxy/
  ProxyDocumentoTest.java
docs/
  flujo_agentico.md
  infografia_patron.png
  uml/
    diagrama_clases_proxy.svg
    diagrama_secuencia_proxy.svg
pom.xml
```

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.8 o superior.

## Compilar y ejecutar

```powershell
mvn clean test
mvn package
java -jar target\gof-proxy-1.0.0.jar
```

La ejecución muestra una lectura permitida, reutilización, una denegación y una segunda
denegación que demuestra que no se creó el objeto real.

## Validación

Las pruebas verifican carga diferida, reutilización, denegación sin creación y acceso
administrativo. Revise los diagramas SVG y la infografía dentro de `docs/`.
