# Práctica cooperativa UD1 - HTTP y Hello Server

## Equipo y responsabilidades

**Equipo Hamburguesa**

| Integrante | GitHub | Responsabilidad prevista |
|---|---|---|
| Irene Foncubierta Lobatón | `@ifonlob` | HTTP / traza y seguridad / error |
| Jordi Antonio Vázquez López | `@jvazlop` | Endpoint / TDD e integración / documentación |


## Rutas y cliente HTTP

| Método | Ruta | Respuesta correcta |
|---|---|---|
| GET | `/` | `200`, HTML con el saludo |
| GET | `/api/hello` | `200`, JSON con `message` |
| GET | `/api/info` | `200`, JSON con `application` y `purpose` |
| GET | `/health` | `200`, JSON con `status: UP` |

El contrato de `/api/info` es:

```json
{"application":"hello-server","purpose":"observe-server-execution"}
```

## Pruebas y evidencias

**8 pruebas, 0 fallos, 0 errores y 0 omitidas `BUILD SUCCESS`.**
Cuatro pruebas usan MockMvc para los contratos originales otras cuatro arrancan
Tomcat en un puerto aleatorio y hacen peticiones HTTP reales para comprobar la
cabecera de seguridad, el HTML, el JSON y los errores 404/405.

| Evidencia | Documento |
|---|---|
| Rojo de `/api/info`, anterior a su implementación | [TDD rojo](docs/evidencias/tdd-rojo.md) |
| Verde original de cuatro pruebas y repaso de refactorización | [TDD verde](docs/evidencias/tdd-verde.md) |
| Traza original y actual, cliente/servidor y explicación HTTP | [HTTP](docs/evidencias/http-api-info.md) |
| Errores reales 404/405 y medida HTTP implementada | [Seguridad y error](docs/evidencias/seguridad-error.md) |
| Rojo de seguridad y verificación actual de ocho pruebas | [Verificación](docs/evidencias/verificacion-actual.md) |


![Rojo original: 404 en lugar de 200](docs/evidencias/tdd-rojo.png)
![Verde original: cuatro pruebas correctas](docs/evidencias/tdd-verde.png)
![Petición original con HTTPie](docs/evidencias/http-api-info.png)

## Seguridad y alcance

`HttpSecurityFilter` añade `X-Content-Type-Options: nosniff` sin cambiar los
cuerpos de las rutas existentes. Asimismo, las pruebas comprueban que también aparece en
los errores y que sus cuerpos no incluyen trazas, excepciones ni mensajes
internos en la configuración probada.



