# Pruebas funcionales de v1.0

**Autor:** Manuel Fernando Quintero Posso  
**Incremento:** 1  
**Versión:** v1.0  
**Fecha:** 15 de diciembre de 2026  
**Entorno:** Java 17, Visual Studio Code y consola de Windows.

## Resultados

| ID | Caso de prueba | Resultado esperado | Estado |
|---|---|---|---|
| P01 | Introducir una letra correcta | Aparece en todas sus posiciones | Superado |
| P02 | Introducir una letra incorrecta | Suma un fallo y avanza el dibujo | Superado |
| P03 | Repetir una letra | Avisa y no consume otro intento | Superado |
| P04 | Introducir varias letras (`abc`) | Rechaza la entrada | Superado |
| P05 | Introducir un número (`7`) | Rechaza la entrada | Superado |
| P06 | Introducir una entrada vacía | Rechaza la entrada | Superado |
| P07 | Introducir una letra minúscula | Se procesa correctamente | Superado |
| P08 | Adivinar la palabra completa | Muestra victoria | Superado |
| P09 | Cometer seis fallos | Muestra derrota | Superado |
| P10 | Escribir `SALIR` | Termina la partida | Superado |

## Defectos detectados

No se detectaron defectos durante estas pruebas.

## Conclusión

Los diez casos de prueba funcional produjeron el comportamiento
esperado. La versión cumple los requisitos básicos del incremento 1.
