# Probando la ruta con HTTPie

Captura del 3 de diciembre de 2026 con HTTPie 3.2.4.
Arrancamos la aplicación en una terminal:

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

La ruta responde por HTTP real, no solo con MockMvc. Esta captura comprueba el
endpoint; la explicación de HTTP y la parte de seguridad/error de Irene siguen
pendientes de su trabajo y revisión.
