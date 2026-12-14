# CMEPPS - Práctica de medición del software
Desarrollo del juego del ahorcado en Java
# El juego del ahorcado

Aplicación Java de consola desarrollada para la práctica de medición
del software de CMEPPS.

## Autor

Manuel Fernando Quintero Posso

## Versión 1.0

La primera versión permite jugar una partida contra el sistema e incluye:

- Selección aleatoria de una palabra predefinida.
- Representación de la palabra mediante guiones.
- Introducción y validación de letras.
- Visualización de las letras acertadas en todas sus posiciones.
- Control de un máximo de seis intentos fallidos.
- Representación progresiva del ahorcado.
- Detección de victoria o derrota.
- Control de letras repetidas sin consumir intentos.

## Requisitos

- Java 17 o superior.

## Estructura

El código fuente se encuentra en `src/Ahorcado.java`.

## Compilación

Desde la raíz del repositorio:

javac -encoding UTF-8 -d out src/Ahorcado.java

## Ejecución

java -cp out Ahorcado
