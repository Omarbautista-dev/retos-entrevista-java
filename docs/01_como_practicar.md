# Cómo practicar para una entrevista técnica

## Objetivo de cada sesión

No se trata de resolver muchos problemas rápido, sino de entrenar el proceso
que harás en la entrevista:

1. Entender el enunciado.
2. Hacer preguntas y proponer ejemplos.
3. Diseñar una solución.
4. Escribir código correcto.
5. Probarlo con casos límite.
6. Explicar su complejidad.

## Estructura recomendada de una sesión (45–60 min)

| Fase | Tiempo | Qué haces |
|------|--------|-----------|
| Entender | 5 min | Lee el Javadoc, reformula el problema y anota entradas/salidas. |
| Planear | 10 min | Piensa en fuerza bruta, patrones posibles y complejidad. |
| Codificar | 20–25 min | Implementa sin mirar la guía. |
| Probar | 10 min | Ejecuta el `main`, añade casos límite y corrige. |
| Explicar | 5 min | Di en voz alta la idea, la complejidad y los trade-offs. |

Si el reto es experto, puedes dividirlo en dos sesiones.

## Regla de los 15 minutos

Si llevas **15 minutos bloqueado**:

1. Relee el enunciado y tus notas.
2. Escribe la fuerza bruta, aunque sea ineficiente.
3. Ejecuta un ejemplo a mano.
4. Lee solo las **preguntas guía** de la guía del nivel.
5. Si sigues bloqueado, lee el **enfoque conceptual**.

No pases directamente a buscar una solución completa: el aprendizaje está en
reconstruir el razonamiento.

## Cómo usar el runner de pruebas

Cada reto tiene un `main` con casos preparados. Al principio verás algo así:

```text
[FALLO] caso básico  (esperado: [0, 1], obtenido: [-1, -1])
```

Eso es normal. Cuando todos los casos estén en `[OK]`, no te detengas:

- Añade un caso vacío.
- Añade un caso con un solo elemento.
- Añade negativos, duplicados o valores extremos.
- Piensa qué pasaría con una entrada muy grande.
- Comprueba que no modificas datos que no deberías.

## Cómo estudiar un reto después de resolverlo

Haz una ficha breve con:

```text
Reto:
Idea principal:
Complejidad temporal:
Complejidad espacial:
Caso límite que casi se me escapa:
Error que cometí:
¿Puedo explicarlo en 2 minutos?
```

Estas fichas son oro para el repaso antes de la entrevista.

## Qué hacer si no llegas a la solución óptima

En una entrevista real, una solución correcta y bien explicada vale más que una
solución óptima a medias. Practica este orden:

1. Propón la fuerza bruta y di su complejidad.
2. Identifica el cuello de botella.
3. Propón una mejora.
4. Si no puedes implementar la óptima, implementa la correcta y explica qué
   harías para optimizarla.

## Rutina de repaso

- **Día 1:** resuelves el reto.
- **Día 3:** lo repites desde cero, sin mirar tu código.
- **Día 7:** lo explicas en voz alta y comparas complejidades.
- **Día 14:** lo intentas de nuevo con otro enfoque, si existe.

La repetición espaciada es más efectiva que resolver 10 problemas nuevos
seguidos.

## Señales de que estás listo

- Puedes explicar cada solución sin mirar el código.
- Identificas la complejidad temporal y espacial sin calcularla mucho.
- Propones casos límite antes de ejecutar.
- Sabes cuándo un enfoque no escala y por qué.
- Puedes escribir código limpio sin depender del autocompletado.
- Puedes comparar dos soluciones y defender cuál elegir.
