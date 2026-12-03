# Práctica cooperativa UD1

## Integrantes y reparto de tareas

- **Equipo:** Equipo Hamburguesa
- **Integrantes y usuario GitHub:** Irene Foncubierta Lobatón y Jordi Antonio Vázquez lópez 
- **Responsabilidades/slices:** identificar quién se responsabiliza de cada
  evidencia; el trabajo puede revisarse en equipo.

| Integrante | Usuario GitHub | Slice o responsabilidad |
|---|---|---|
| Irene Foncubierta Lobatón | `@ifonlob` | HTTP / traza |
| Jordi Antonio Vázquez lópez  | `@jvazlop` | Endpoint y prueba TDD |
| Irene Foncubierta Lobatón | `@ifonlob` | Seguridad o error controlado |
| Jordi Antonio Vázquez lópez  | `@jvazlop` | Integración, documentación y apoyo |

## Arrancar el proyecto

Necesitamos JDK 25, Git y acceso a Maven Central para descargar las dependencias.
Los comandos se ejecutan desde la carpeta que contiene `pom.xml`.

En Windows:

```powershell
java -version
.\mvnw.cmd --version
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

En Linux/macOS, usamos `./mvnw` en lugar de `.\mvnw.cmd`.
La aplicación arranca en `http://localhost:8080`. Para pararla, `Ctrl+C`.

## Endpoint y pruebas TDD

El endpoint ya devuelve `application: hello-server` y
`purpose: observe-server-execution` como JSON. No hemos cambiado las otras rutas.

Lo hemos comprobado con JDK 25.0.4.1 y Maven Wrapper 3.9.11:

```powershell
.\mvnw.cmd --version
.\mvnw.cmd test
```

Primero pasaron las tres pruebas originales. Después añadimos la prueba nueva,
vimos el 404 y solo entonces implementamos la ruta. Ahora pasan las cuatro,
sin fallos ni errores.

- [Rojo: prueba antes de la implementación](docs/evidencias/tdd-rojo.md).
- [Verde y repaso de refactorización](docs/evidencias/tdd-verde.md).
- [Petición y respuesta reales con HTTPie](docs/evidencias/http-api-info.md).

### Captura del rojo en IntelliJ

Reprodujimos el commit `1c2a224` en una copia separada para capturar el fallo
sin tocar la implementación actual. Recortamos la imagen para no mostrar
rutas personales.

![Prueba de api info fallando con 404 en lugar de 200](docs/evidencias/tdd-rojo.png)

### Captura del verde

Las cuatro pruebas pasan sin fallos ni errores.

![Cuatro pruebas correctas y BUILD SUCCESS](docs/evidencias/tdd-verde.png)

### Captura de la petición HTTP

HTTPie recibe un `200`, contenido JSON y los dos campos esperados.
Los comandos utilizados están en la evidencia textual enlazada arriba.
Las capturas están recortadas para ocultar las rutas personales.

![Petición a api info y respuesta JSON correcta](docs/evidencias/http-api-info.png)

Para probarlo en local, arranca `.\mvnw.cmd spring-boot:run` y, desde otra
terminal, ejecuta `http GET http://localhost:8080/api/info`. Para parar el
servidor, usa `Ctrl+C` en la terminal de arranque.
En Linux/macOS, los mismos comandos Maven se lanzan con `./mvnw`.

## Organización y revisión

Usamos `develop` para integrar el trabajo del equipo. Los cambios del reparto
ya llegaron ahí en la [PR #4](https://github.com/ifonlob/PracticaCooperativa/pull/4).
Los hemos incorporado a `feat/documentacion-api-info`, manteniendo el endpoint,
las pruebas y las evidencias que teníamos.

Separamos el trabajo en `feat/api-info-tdd` para el endpoint y las pruebas,
y `feat/documentacion-api-info` para la documentación y la captura HTTP.
Esta última incluye la rama del endpoint y la actualización de `develop`;
su PR debe ir contra `develop`.

Las tareas de Irene están en los issues
[HTTP y traza #1](https://github.com/ifonlob/PracticaCooperativa/issues/1) y
[Seguridad y error #2](https://github.com/ifonlob/PracticaCooperativa/issues/2).
Siguen abiertos: la captura del endpoint no da por terminadas esas tareas.

La propuesta de nuestra parte se envía en una PR contra `develop`.
Quedan pendientes el issue de nuestra parte, la revisión de Irene,
incorporar sus evidencias y preparar el issue de entrega y el tag o release.
No marcamos como terminado lo que todavía no está demostrado.

## Alcance y evidencias

Tenemos Spring Boot 4.0.5, JDK 25, las rutas `/`, `/api/hello`, `/health` y
`/api/info`, y cuatro pruebas. No hemos añadido base de datos, CRUD,
autenticación, roles ni OpenAPI.

Las evidencias enlazadas son fragmentos de ejecuciones reales y capturas
del rojo, del verde y de HTTP en IntelliJ. No subimos tokens, cookies reales,
credenciales ni rutas personales; cualquier valor sensible debe aparecer como
`<REDACTED>`.
