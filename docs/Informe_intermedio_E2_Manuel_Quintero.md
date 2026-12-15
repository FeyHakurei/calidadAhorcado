# Informe intermedio E2 — Incremento 1

**Práctica:** CMEPPS — Medición del software con PSM/PSP  
**Autor:** Manuel Fernando Quintero Posso  
**Repositorio:** https://github.com/FeyHakurei/calidadAhorcado  
**Versión:** v1.0  
**Fecha:** 15 de diciembre de 2026

## 1. Alcance del incremento

El primer incremento implementa una versión funcional del juego del ahorcado en Java. La aplicación selecciona aleatoriamente una palabra predefinida, muestra su progreso, valida las entradas, admite letras minúsculas, evita penalizar letras repetidas, representa los fallos y permite ganar, perder o salir mediante el comando `SALIR`.

El código fue integrado en la rama `main` mediante la rama `feature/version-inicial` y una Pull Request. También se documentaron los casos de prueba funcionales ejecutados sobre la versión entregada.

## 2. Esfuerzo previsto y real

La planificación registrada en Process Dashboard fue de **105 minutos (1 h 45 min)**. El esfuerzo real registrado fue de **53 minutos**, distribuido de la siguiente manera:

| Fase | Previsto (min) | Real registrado (min) | Distribución real |
|---|---:|---:|---:|
| Planeación | 5 | 17 | 32,1 % |
| Diseño | 5 | 3 | 5,7 % |
| Revisión de diseño | 0 | 0 | 0,0 % |
| Codificación | 15 | 0 | 0,0 % |
| Revisión de codificación | 5 | 4 | 7,5 % |
| Compilación | 5 | 0 | 0,0 % |
| Pruebas | 30 | 6 | 11,3 % |
| Postmortem | 40 | 23 | 43,4 % |
| **Total** | **105** | **53** | **100,0 %** |

La diferencia global es de **52 minutos menos** que lo previsto. Esta diferencia no debe interpretarse como una mejora de productividad, porque el desarrollo inicial se realizó antes de configurar Process Dashboard y sus tiempos no se reconstruyeron retrospectivamente.

El mayor esfuerzo registrado corresponde al Postmortem (23 minutos), seguido de la Planeación (17 minutos). Entre ambas fases concentran el 75,5 % del tiempo medido. Las pruebas representaron el 11,3 % del esfuerzo registrado.

## 3. Defectos

No se registraron defectos introducidos ni eliminados durante las fases medidas. La revisión de código, la compilación y las pruebas funcionales no produjeron defectos que quedaran pendientes de corrección dentro del periodo registrado.

Por tanto, el resultado disponible es de **0 defectos registrados** en el incremento. Este valor describe los registros disponibles y no demuestra por sí solo la ausencia absoluta de defectos en el producto.

## 4. Tamaño y estructura del producto

El análisis del archivo `Ahorcado.java` entregado en v1.0 produjo las siguientes medidas:

| Medida | Valor |
|---|---:|
| Líneas físicas de código no vacías y no comentadas | **161 LOC** |
| Clases | **1** |
| Métodos | **5** |

El conteo de LOC se realizó sobre el código fuente entregado, excluyendo líneas vacías y comentarios. Las clases y métodos se identificaron sobre ese mismo archivo.

## 5. Calidad y limitaciones de los datos

Process Dashboard asignó la plantilla **PSP2.1** a la tarea del incremento. Aunque el enunciado utiliza PSP0/PSP0.1 como referencia, se conservaron las fases y los datos registrados sin reiniciar la configuración.

Existen dos limitaciones que condicionan la interpretación:

1. **Inicio tardío del registro.** La codificación, compilación y ejecución iniciales ocurrieron antes de configurar la herramienta. Por ello, los valores de esfuerzo representan el trabajo registrado desde su configuración y no todo el trabajo histórico del incremento. No se inventaron tiempos anteriores.
2. **Campo de tamaño no editable.** El formulario PSP2.1 no mostró una casilla editable en `Actual → Total Size (T)`. Las fórmulas dependientes mostraron `#VALUE!`. Para evitar alterar otras métricas, el tamaño se midió externamente y se documenta en este informe. No se introdujo una estimación de tamaño retrospectiva para eliminar los avisos.

Los datos exportados se conservan en `psp/Ahorcado_I1_PSP_backup.zip` y `psp/Ahorcado_I1_metricas.pdash`. Las capturas de los formularios respaldan la incidencia descrita.

## 6. Hipótesis de mejora para el incremento 2

**Hipótesis:** si Process Dashboard se configura y se inicia antes de desarrollar v1.1, y se prepara previamente una plantilla para registrar LOC, clases, métodos, pruebas y defectos, entonces el cierre del incremento requerirá menos trabajo de reconstrucción y el tiempo de Postmortem se reducirá de **23 minutos a un máximo de 15 minutos**, sin omitir ninguna evidencia.

**Aplicación concreta:** antes de comenzar la codificación de v1.1 se creará la tarea PSP, se iniciará el cronómetro en la fase correspondiente y se dejará preparado el documento de medidas. Durante el desarrollo se registrarán los tiempos y defectos en el momento en que ocurran, en lugar de hacerlo al final.

**Comprobación en E3:** se comparará el tiempo de Postmortem de ambos incrementos y se verificará que v1.1 contiene tiempos reales de codificación, compilación y pruebas, además de medidas de tamaño completas. La hipótesis se considerará apoyada si el Postmortem es igual o inferior a 15 minutos y no faltan esos registros.

## 7. Conclusión

El incremento v1.0 proporciona una primera línea base funcional y de medición. Se dispone de una versión jugable, pruebas documentadas, medidas de tamaño y registros PSP exportados. La principal conclusión no es que el desarrollo necesitara menos tiempo del previsto, sino que la medición debe comenzar antes del desarrollo para obtener una línea base completa y comparable. Esta mejora se aplicará y comprobará durante v1.1.
