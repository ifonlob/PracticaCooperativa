# Probando la ruta con HTTPie

```powershell
.\mvnw.cmd spring-boot:run
```

En otra terminal ejecutamos:

```powershell
http --ignore-stdin --pretty=none --print=HhBb GET http://localhost:8080/api/info
```

Salida real:

```http
GET /api/info HTTP/1.1
Accept-Encoding: gzip, deflate, zstd
Accept: */*
Connection: keep-alive
User-Agent: HTTPie/3.2.4
Host: localhost:8080

HTTP/1.1 200
Content-Type: application/json
Content-Length: 67
Date: Thu, 03 Dec 2026 12:54:14 GMT
Keep-Alive: timeout=60
Connection: keep-alive

{"application":"hello-server","purpose":"observe-server-execution"}
```

## Qué ocurre en esta petición

- **Cliente:** HTTPie, ejecutado en una terminal. Construye el mensaje HTTP y
  muestra la respuesta no ejecuta el controlador Java.
- **Servidor:** la aplicación Spring Boot, con Tomcat embebido. Recibe la
  petición, Spring MVC localiza `HelloController.info()` y serializa el `Map`
  devuelto como JSON.
- **Destino:** `localhost:8080` identifica el equipo local y el puerto. La
  cabecera `Host` transporta ese destino HTTP.
- **Método y ruta:** `GET /api/info` solicita la representación del recurso.
  Esta petición no contiene cuerpo.
- **Estado:** `200` indica que el servidor ha atendido correctamente la petición.
  No significa que todas las rutas o todos los métodos sean válidos.
- **Cabeceras de petición:** `Accept: */*` permite cualquier tipo de respuesta
  `Accept-Encoding` anuncia compresiones aceptadas y `User-Agent` identifica
  al cliente.
- **Cabeceras de respuesta:** `Content-Type: application/json` indica cómo
  interpretar el cuerpo `Content-Length: 67` expresa su longitud en bytes.
  `Date` es la fecha del mensaje. `Connection` y `Keep-Alive` se refieren a la
  conexión, no a una sesión autenticada.
- **Cuerpo de respuesta:** contiene los dos valores del contrato de `/api/info`.
  JSON representa datos no es el HTML que devuelve `/`.

## Verificación actual con curl

Arranque en Linux/macOS:

```bash
./mvnw spring-boot:run "-Dspring-boot.run.arguments=--server.address=127.0.0.1 --server.port=18080"
```

Desde otra terminal:

```bash
curl -i -v -H "Accept: application/json" http://127.0.0.1:18080/api/info
```


```http
GET /api/info HTTP/1.1
Host: 127.0.0.1:18080
User-Agent: curl/8.14.1
Accept: application/json

HTTP/1.1 200
X-Content-Type-Options: nosniff
Content-Type: application/json
Content-Length: 67
Date: Thu, 03 Dec 2026 15:21:49 GMT

{"purpose":"observe-server-execution","application":"hello-server"}
```
