# Medidas de los incrementos 1 y 2 — E3

**Autor:** Manuel Fernando Quintero Posso  
**Repositorio:** https://github.com/FeyHakurei/calidadAhorcado  
**Versión analizada:** v1.1  
**Fecha:** 19 de diciembre de 2026

## 1. Esfuerzo por fases

Tiempos expresados en minutos efectivos registrados en Process Dashboard.

| Fase | Plan v1.0 | Real v1.0 | Plan v1.1 | Real v1.1 |
|---|---:|---:|---:|---:|
| Planeación | 5 | 17 | 15 | 10 |
| Diseño | 5 | 3 | 20 | 7 |
| Revisión de diseño | 0 | 0 | 5 | 3 |
| Codificación | 15 | 0 | 90 | 41 |
| Revisión de codificación | 5 | 4 | 15 | 8 |
| Compilación | 5 | 0 | 10 | 3 |
| Pruebas | 30 | 6 | 45 | 10 |
| Postmortem | 40 | 23 | 15 | 7 |
| **Total** | **105** | **53** | **215** | **89** |

La comparación del esfuerzo total debe interpretarse con cautela: el registro de v1.0 comenzó después de su desarrollo inicial, mientras que v1.1 se midió desde la planificación.

## 2. Distribución del esfuerzo real de v1.1

| Fase | Minutos | Porcentaje |
|---|---:|---:|
| Planeación | 10 | 11,2 % |
| Diseño | 7 | 7,9 % |
| Revisión de diseño | 3 | 3,4 % |
| Codificación | 41 | 46,1 % |
| Revisión de codificación | 8 | 9,0 % |
| Compilación | 3 | 3,4 % |
| Pruebas | 10 | 11,2 % |
| Postmortem | 7 | 7,9 % |
| **Total** | **89** | **100,0 %*** |

\* La suma puede presentar una diferencia de una décima debido al redondeo.

## 3. Tamaño y estructura

| Medida | v1.0 | v1.1 | Variación |
|---|---:|---:|---:|
| LOC físicas no vacías y no comentadas | 161 | 310 | +149 |
| Clases | 1 | 1 | 0 |
| Métodos | 5 | 15 | +10 |

El crecimiento se corresponde con la incorporación del menú, el modo de competición, la entrada oculta de palabras, la alternancia de roles, el marcador y el control de resultados.

## 4. Defectos y pruebas

- Defectos registrados en v1.0: **0**.
- Defectos registrados en v1.1: **0**.
- Pruebas funcionales documentadas en v1.0: **10 superadas**.
- Pruebas funcionales y de regresión documentadas en v1.1: **14 superadas**.

Los valores de defectos representan los registros disponibles y no demuestran por sí solos la ausencia absoluta de defectos.

## 5. Comprobación de la hipótesis de mejora

La hipótesis formulada en E2 establecía que configurar Process Dashboard antes del desarrollo y preparar las plantillas de medición permitiría reducir el Postmortem de 23 minutos a un máximo de 15, sin omitir evidencias.

| Condición | Resultado |
|---|---|
| Postmortem de v1.1 igual o inferior a 15 minutos | **Cumplida: 7 minutos** |
| Registro de codificación | **Cumplido: 41 minutos** |
| Registro de compilación | **Cumplido: 3 minutos** |
| Registro de pruebas | **Cumplido: 10 minutos** |
| Medidas de tamaño completas | **Cumplidas: 310 LOC, 1 clase y 15 métodos** |
| Pruebas y regresión documentadas | **Cumplidas: 14 casos superados** |

La hipótesis queda **apoyada por los datos del incremento**. El Postmortem se redujo en 16 minutos respecto a v1.0 y se dispuso de registros de todas las fases. Esta evidencia corresponde a un único incremento y no demuestra que el resultado se repita necesariamente en proyectos futuros.

## 6. Limitaciones

- En v1.0 faltan los tiempos del desarrollo inicial anteriores a la configuración de Process Dashboard; no se reconstruyeron retrospectivamente.
- En ambos incrementos el tamaño se midió externamente porque el formulario PSP2.1 no ofreció el campo editable `Actual → Total Size (T)`.
- Las métricas de esfuerzo representan minutos efectivos registrados, no duración de calendario.
- No se equipara una GitHub Release con un despliegue en producción.

## 7. Enlaces de versiones

- v1.0: https://github.com/FeyHakurei/calidadAhorcado/releases/tag/v1.0
- v1.1: https://github.com/FeyHakurei/calidadAhorcado/releases/tag/v1.1
