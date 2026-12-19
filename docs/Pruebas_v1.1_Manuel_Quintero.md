# Pruebas funcionales y de regresión de v1.1

**Autor:** Manuel Fernando Quintero Posso  
**Incremento:** 2  
**Versión:** v1.1  
**Fecha:** 19 de diciembre de 2026  
**Entorno:** Java 17, Visual Studio Code y consola de Windows.

## Resultados

| ID | Caso de prueba | Resultado esperado | Estado |
|---|---|---|---|
| P01 | Introducir `9` en el menú principal | Rechaza la opción y vuelve a mostrar el menú | Superado |
| P02 | Introducir `abc` en el modo individual | Rechaza la entrada por no ser una única letra | Superado |
| P03 | Introducir `7` en el modo individual | Rechaza la entrada por no ser una letra | Superado |
| P04 | Introducir una letra correcta y repetirla | La muestra en sus posiciones y la repetición no consume intentos | Superado |
| P05 | Escribir `SALIR` durante el modo individual | Cancela la partida y vuelve al menú principal | Superado |
| P06 | Introducir una palabra secreta válida | La entrada permanece oculta y la palabra queda registrada | Superado |
| P07 | Proponer la palabra `ABC1` | La rechaza por contener un número y vuelve a solicitarla | Superado |
| P08 | Completar dos partidas consecutivas | Alterna los roles de proponente y adivinador | Superado |
| P09 | Adivinar la palabra `JAVA`, repitiendo letras | Otorga un punto al adivinador y no penaliza las repeticiones | Superado |
| P10 | Agotar seis intentos sin completar la palabra | Otorga un punto al jugador proponente | Superado |
| P11 | Alcanzar tres victorias en la tercera partida | Termina anticipadamente la competición con marcador 0–3 | Superado |
| P12 | Empatar 2–2 después de cuatro partidas | Permite disputar la quinta y última partida | Superado |
| P13 | Completar la quinta partida con marcador 2–2 | Termina la competición con marcador 2–3 y anuncia el ganador | Superado |
| P14 | Regresión de las reglas básicas de v1.0 | Mantiene guiones, aciertos, seis fallos, validación y salida | Superado |

## Defectos detectados

No se detectaron defectos durante los casos de prueba ejecutados. Las incidencias de ubicación del terminal ocurridas antes de compilar no fueron defectos del código y no se registraron como tales.

## Evidencias destacadas

- La competición de finalización anticipada terminó con **Ana 0 — 3 Luis** en la tercera partida.
- La competición de duración máxima terminó con **Ana 2 — 3 Lluis** tras disputar la quinta partida.
- En ambas competiciones se alternaron correctamente los roles en cada ronda.
- Las palabras secretas se introdujeron mediante entrada oculta de consola.

## Conclusión

Los catorce casos ejecutados produjeron el comportamiento esperado. La ampliación de dos jugadores cumple las reglas de alternancia, puntuación y finalización al mejor de cinco, y las funcionalidades básicas de v1.0 se conservan correctamente.
