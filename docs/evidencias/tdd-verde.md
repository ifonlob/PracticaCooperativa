# Ahora, el verde

Ejecución del 3 de diciembre de 2026 con Java 25.0.4.1 y Maven 3.9.11.
Tras guardar el rojo, añadimos el método de `/api/info` al controlador.
Devuelve un `Map` con los dos campos del contrato, igual que las otras rutas JSON.

```powershell
.\mvnw.cmd test
```

Fragmento de la salida real:

```text
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 2.007 s -- in edu.iesrafaelalberti.dwes.helloserver.HelloControllerTest
[INFO] Results:
[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

Pasan la prueba nueva y las tres originales.

## Repaso de refactorización

Revisamos nombres, imports y consistencia con el controlador. La prueba comprueba
estado, tipo JSON y los dos valores mediante `jsonPath`, sin depender del orden
de los campos. No se han añadido dependencias ni código extra.

No vemos una refactorización necesaria: el método ya es pequeño y sigue el
estilo de las rutas existentes.
