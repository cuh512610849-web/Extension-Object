# Flujo agéntico asistido

## Objetivo

Crear una implementación completa del patrón GoF Proxy, reemplazar el proyecto previo,
generar documentación técnica y UML, y dejar el resultado listo para publicar en el
repositorio completamente nuevo `GoF Proxy`.

## Entradas

- Caso de uso con solicitud permitida, denegada y carga diferida.
- Workspace con código Java previo que pertenecía a otro patrón.
- Requisitos de nombres y mensajes en español.
- Entregables: README, flujo agéntico, UML SVG e infografía.

## Pasos

1. Se revisó el estado Maven, Git, README y estructura previa.
2. Se identificó que el proyecto existente no correspondía al caso solicitado.
3. Se eliminaron los fuentes previos y se prepararon las carpetas nuevas.
4. Se creó la interfaz `RecursoDocumento`.
5. Se implementó `RecursoReal` como recurso costoso.
6. Se implementó `ProxyDocumento` con autorización y carga diferida.
7. Se añadió `PoliticaAcceso` y roles.
8. Se creó `Principal` para demostrar permitidos, denegados y reutilización.
9. Se añadieron pruebas JUnit.
10. Se generó documentación, diagramas SVG e infografía.
11. Se ejecutarán compilación, pruebas y demostración.
12. Se realizará revisión humana y publicación en GitHub.

## Agentes o herramientas utilizadas

- GitHub Copilot en VS Code: diseño, modificación y documentación.
- PowerShell: limpieza de carpetas y ejecución de comandos.
- Apache Maven y JUnit 5: compilación y pruebas.
- Java 17: ejecución del programa.
- SVG y herramientas gráficas: elaboración de los entregables visuales.

## Archivos generados

- `src/main/java/proxy/`
- `src/test/java/proxy/ProxyDocumentoTest.java`
- `pom.xml`
- `README.md`
- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases_proxy.svg`
- `docs/uml/diagrama_secuencia_proxy.svg`
- `docs/infografia_patron.png`

## Validación humana

La persona responsable debe confirmar:

- `mvn clean test` finaliza sin errores.
- El JAR demuestra una lectura permitida.
- La segunda lectura reutiliza el recurso real.
- Una lectura denegada no crea el recurso real.
- Los SVG muestran los roles del patrón.
- La infografía contiene definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.
