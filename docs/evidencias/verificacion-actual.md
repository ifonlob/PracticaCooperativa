# Verificación local

## Entorno

| Componente | Versión comprobada |
|---|---|
| Java | OpenJDK 25.0.3 |
| Maven Wrapper | Apache Maven 3.9.11 |
| Spring Boot | 4.0.5 |
| Cliente HTTP manual | curl 8.14.1 |
| Sistema | Linux, amd64 |


## Rojo de la cabecera de seguridad

Primero se añadió `HttpSecurityTest`, sin crear todavía `HttpSecurityFilter`.
Se ejecutó:

```bash
./mvnw -B -ntp -Dtest=HttpSecurityTest test
```

Fragmentos reales:

```text
Expecting Optional to contain:
  "nosniff"
but was empty.

[ERROR] Tests run: 4, Failures: 4, Errors: 0, Skipped: 0
[INFO] BUILD FAILURE
```

Las peticiones llegaron al servidor y comprobaron sus estados y cuerpos.
Las cuatro pruebas fallaron por la ausencia de la cabecera, no por compilación
ni por imposibilidad de arrancar Tomcat. Esta secuencia se ejecutó localmente
no existen commits rojo/verde separados de esta ampliación. No se altera ni se
sustituye la [evidencia TDD histórica del endpoint](tdd-rojo.md).

## Verde y empaquetado

Después se añadió el filtro y se ejecutó:

```bash
./mvnw -B -ntp clean verify
```

Fragmentos reales:

```text
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 1.643 s -- in edu.iesrafaelalberti.dwes.helloserver.HttpSecurityTest
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.202 s -- in edu.iesrafaelalberti.dwes.helloserver.HelloControllerTest
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

Se generó el JAR ejecutable
`target/ud1-practica-cooperativa-0.0.1-SNAPSHOT.jar`.

## Cobertura comprobada

- `HelloControllerTest`: contratos originales de HTML, saludo JSON, información
  de la aplicación y salud, mediante MockMvc.
- `HttpSecurityTest`: Tomcat real en un puerto aleatorio, cliente HTTP del JDK,
  HTML/JSON con `nosniff`, ruta inexistente 404 y método no admitido 405.
- Los errores incluyen tipo JSON y estado correcto, sin campos `trace`,
  `exception` o `message` ni nombres internos comprobados.
- Los clientes tienen límites de conexión/petición y se cierran tras cada prueba.

## Arranque y cliente externo

También se arrancó el proyecto con Maven Wrapper, restringido a
`127.0.0.1:18080`, y se hicieron peticiones reales con curl:

| Petición | Estado | Tipo | `nosniff` |
|---|---|---|---|
| `GET /` | 200 | `text/htmlcharset=UTF-8` | Sí |
| `GET /api/hello` | 200 | `application/json` | Sí |
| `GET /api/info` | 200 | `application/json` | Sí |
| `GET /health` | 200 | `application/json` | Sí |
| `GET /ruta-inexistente` | 404 | `application/json` | Sí |
| `POST /api/info` | 405 | `application/json` | Sí |

El servidor de comprobación se detuvo al terminar. Las trazas completas
relevantes están en [HTTP](http-api-info.md) y [seguridad/error](seguridad-error.md).
