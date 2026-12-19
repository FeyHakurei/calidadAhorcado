# Diseño de v1.1 — Competición entre dos jugadores

**Autor:** Manuel Fernando Quintero Posso  
**Proyecto:** El juego del ahorcado  
**Incremento:** 2  
**Versión:** v1.1

## 1. Objetivo

Ampliar la versión v1.0 con un modo de competición entre dos jugadores al mejor de cinco partidas, conservando el modo individual y las reglas originales.

## 2. Alcance funcional

La aplicación presentará un menú con tres opciones:

1. Modo individual contra el sistema.
2. Competición entre dos jugadores.
3. Salir.

En la competición, cada jugador introducirá su nombre. En cada partida uno propondrá una palabra y el otro intentará adivinarla. Los roles se alternarán en la siguiente partida.

Cada partida otorgará un punto:

- Si el adivinador completa la palabra, puntúa el adivinador.
- Si agota los seis intentos fallidos, puntúa el proponente.

El primer jugador que alcance tres puntos ganará la competición. Como máximo se disputarán cinco partidas.

## 3. Reglas conservadas de v1.0

- Se muestran guiones para las posiciones no adivinadas.
- Las letras acertadas aparecen en todas sus posiciones.
- Se admiten minúsculas y se normalizan a mayúsculas.
- Las entradas que no sean una única letra se rechazan.
- Repetir una letra no consume un intento.
- El dibujo progresa con los fallos hasta un máximo de seis.
- El comando `SALIR` permite abandonar una partida sin otorgar puntos.

## 4. Introducción oculta de la palabra

El proponente introducirá la palabra mediante `Console.readPassword()` cuando la aplicación se ejecute en una consola compatible. Si no hay una consola de este tipo, como puede ocurrir en el terminal integrado del IDE, se utilizará un `JPasswordField` de Swing.

La palabra deberá contener al menos una letra y no podrá incluir números, espacios ni símbolos. Si la entrada no es válida, se volverá a solicitar. Si el proponente cancela, la competición volverá al menú sin modificar el marcador.

## 5. Diseño lógico

Se conservará una única clase pública, `Ahorcado`, y se separarán las responsabilidades en métodos:

| Elemento | Responsabilidad |
|---|---|
| `main` | Mostrar el menú y dirigir los modos de juego. |
| `jugarModoIndividual` | Seleccionar una palabra predefinida y ejecutar una partida. |
| `jugarCompeticion` | Controlar nombres, rondas, alternancia, puntuaciones y ganador. |
| `solicitarPalabraSecreta` | Leer y validar una palabra sin mostrarla al adversario. |
| `jugarPartida` | Ejecutar el turno del adivinador y devolver su resultado. |
| `esLetraValida` | Validar la entrada de una letra. |
| `esPalabraValida` | Validar la palabra propuesta. |
| `normalizarLetra` | Convertir la letra introducida a mayúscula. |
| `obtenerProgreso` | Construir la representación de la palabra. |
| `palabraAdivinada` | Comprobar si todas las letras fueron descubiertas. |
| `mostrarAhorcado` | Representar el número de fallos. |
| `mostrarMarcador` | Mostrar las victorias acumuladas. |

Un resultado de partida distinguirá entre palabra adivinada, intentos agotados y partida cancelada. Esto evita asignar puntos cuando un jugador escribe `SALIR`.

## 6. Alternancia y finalización

En la primera partida, el jugador 1 será el proponente y el jugador 2 el adivinador. En la segunda se intercambiarán los roles, y así sucesivamente.

Después de cada partida se mostrará el marcador. El bucle terminará cuando:

- Un jugador alcance tres victorias; o
- Se hayan completado cinco partidas.

Con estas reglas siempre existirá un ganador al completar la competición.

## 7. Estrategia de pruebas

Se comprobarán como mínimo:

1. Apertura y funcionamiento del modo individual.
2. Validación del menú.
3. Introducción oculta de una palabra válida.
4. Rechazo de palabras vacías, con números o símbolos.
5. Alternancia de roles entre partidas.
6. Victoria del adivinador y puntuación correspondiente.
7. Derrota del adivinador y puntuación del proponente.
8. Repetición de letras sin penalización.
9. Finalización anticipada al alcanzar tres victorias.
10. Finalización en la quinta partida si el marcador llega 2–2.
11. Cancelación con `SALIR` sin asignación de puntos.
12. Regresión de las entradas válidas e inválidas de v1.0.

## 8. Mejora de proceso aplicada

Process Dashboard se configuró antes de codificar. Las unidades HU01–HU05 se crearon durante la planificación y los tiempos se registrarán por fases. La plantilla de medidas y pruebas se mantendrá durante el desarrollo para reducir el trabajo de Postmortem a un máximo de 15 minutos sin omitir evidencias.
