# Primero, el rojo

Ejecución del 3 de diciembre de 2026 con Java 25.0.4.1 y Maven 3.9.11.
Antes de tocar nada, `.\mvnw.cmd test` pasó las tres pruebas originales:

```text
[INFO] Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

Después añadimos solo `servesApplicationInfo`, sin implementar la ruta.
Ejecutamos en PowerShell:

```powershell
.\mvnw.cmd "-Dtest=HelloControllerTest" test
```

Fragmento de la salida real:

```text
MockHttpServletRequest:
      HTTP Method = GET
      Request URI = /api/info

MockHttpServletResponse:
           Status = 404
    Error message = No static resource api/info.

[ERROR]   HelloControllerTest.servesApplicationInfo:38 Status expected:<200> but was:<404>
[ERROR] Tests run: 4, Failures: 1, Errors: 0, Skipped: 0
[INFO] BUILD FAILURE
```

La prueba compiló y se ejecutó: falló porque faltaba la ruta, no por el entorno.
Solo guardamos el fragmento relevante, sin las rutas locales del log.
