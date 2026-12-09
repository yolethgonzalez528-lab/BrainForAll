# Brain For All

Proyecto Java de escritorio con Eclipse, Java 21 y MySQL.

Para importar: abrir el proyecto en Eclipse, instalar Java 21 y colocar el conector MySQL indicado en lib/. Se requiere la base de datos BrainForAll local; el esquema SQL no se incluyo en el ZIP original. La configuracion original usa root sin contrasena para desarrollo local; no utilizar en produccion.

Se excluyeron archivos compilados y tres utilidades de prueba con contrasenas literales. El repositorio registra el proyecto existente desde su primera carga, no el historial de sprints anteriores.

## Estructura del proyecto

- src/modelo: clases y entidades del sistema.
- src/vista: interfaces gráficas de usuario.
- src/controlador: lógica y conexión con la base de datos.
- lib: información sobre las dependencias.

## Tecnologías utilizadas

- Lenguaje de programación: Java 21.
- Framework de interfaces gráficas: Java Swing.
- Entorno de desarrollo: Eclipse IDE.
- Base de datos: MySQL.
- Conexión a base de datos: JDBC.
- Patrón de arquitectura: MVC (Modelo-Vista-Controlador).
- Control de versiones: Git y GitHub.

## Control de versiones

- main: rama principal del proyecto.
- documentacion-final: actualización de la documentación técnica.
