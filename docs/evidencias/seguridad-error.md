# Seguridad HTTP y errores observados

## Ruta inexistente: 404

```http
GET /ruta-inexistente HTTP/1.1
Host: 127.0.0.1:18080
User-Agent: curl/8.14.1
Accept: application/json

HTTP/1.1 404
X-Content-Type-Options: nosniff
Content-Type: application/json
Transfer-Encoding: chunked
Date: Thu, 03 Dec 2026 15:21:49 GMT

{"timestamp":"2026-12-03T15:21:49.659Z","status":404,"error":"Not Found","path":"/ruta-inexistente"}
```

Spring no encuentra una ruta ni un recurso estático con ese destino.Por lo que, el manejo
de errores predeterminado de Spring Boot genera el JSON solicitado con `Accept`.
No se ha añadido un controlador que convierta el error en un falso `200`.

El cuerpo identifica el estado, el tipo de error, la fecha y la ruta solicitada.

`Transfer-Encoding: chunked` indica el enmarcado de la respuesta en la conexión;
curl muestra el cuerpo ya decodificado. No es cifrado.

## Método no admitido: 405

```http
POST /api/info HTTP/1.1
Host: 127.0.0.1:18080
User-Agent: curl/8.14.1
Accept: application/json

HTTP/1.1 405
X-Content-Type-Options: nosniff
Allow: GET
Content-Type: application/json
Transfer-Encoding: chunked
Date: Thu, 03 Dec 2026 15:21:49 GMT

{"timestamp":"2026-12-03T15:21:49.671Z","status":405,"error":"Method Not Allowed","path":"/api/info"}
```

A diferencia del 404, aquí la ruta existe, pero no admite POST. La cabecera
`Allow: GET` informa del método anunciado por el servidor. No es un rechazo
de autenticación ni una comprobación de roles.

## Medida implementada: tipo explícito y nosniff

Las rutas ya declaran HTML o devuelven JSON con su `Content-Type` correspondiente.
El nuevo
[`HttpSecurityFilter`](../../src/main/java/edu/iesrafaelalberti/dwes/helloserver/HttpSecurityFilter.java)
añade:

```http
X-Content-Type-Options: nosniff
```

Esta cabecera indica a los navegadores que respeten el tipo MIME declarado, en
lugar de adivinar otro a partir del contenido. Reduce riesgos de interpretación
incorrecta del contenido, especialmente en la carga de scripts y estilos. No
ejecuta ninguna comprobación en curl: ese cliente solo permite observarla.

El filtro establece la cabecera antes de continuar la cadena y permite su
ejecución en el despacho de errores. No modifica el contrato JSON ni requiere
añadir Spring Security. Las pruebas HTTP comprueban la cabecera tanto en HTML
y JSON correctos como en las respuestas 404 y 405.

## Límites y tratamiento de las evidencias

- `nosniff` no impide todas las formas de XSS ni sustituye validación,
  autenticación, autorización, HTTPS o una política de seguridad de contenido.
- HTTP sin TLS solo se ha utilizado en el entorno local de la práctica.
- No se ha configurado CORS permisivo ni se han añadido cuentas o credenciales.
- Las trazas no incluyen cookies ni `Authorization`. Si apareciesen en otras
  capturas, sus valores deben sustituirse por `<REDACTED>` antes de guardarlas.
- No se conserva el log completo de arranque porque contiene rutas locales.

El error real documentado aquí es independiente del 404 de la evidencia TDD
original: aquel fallo demostraba que `/api/info` aún no estaba implementado.
