# Checklist y plan de estudio

## Checklist antes de la entrevista

### Conocimiento

- [ ] Puedo resolver los 20 retos sin mirar soluciones.
- [ ] Sé explicar la complejidad de cada solución.
- [ ] Repasé los patrones principales.
- [ ] Repasé teoría Java: colecciones, `equals`/`hashCode`, excepciones,
      streams y concurrencia.
- [ ] Puedo hablar de un proyecto de mi CV en 2 minutos.

### Práctica

- [ ] Hice al menos 2 simulacros completos en voz alta.
- [ ] Practiqué escribir código sin autocompletado.
- [ ] Probé casos límite antes de ejecutar.
- [ ] Repetí los retos que me costaron después de 3 y 7 días.

### Logística

- [ ] Cámara, micrófono y conexión probados.
- [ ] Entorno de código listo (IDE, terminal, Java).
- [ ] Agua y papel para notas.
- [ ] Preguntas preparadas para el entrevistador.

---

## Checklist durante la entrevista

### 1. Entender

- [ ] Repetí el problema con mis palabras.
- [ ] Confirmé entrada, salida y restricciones.
- [ ] Pregunté por casos límite y tamaño de los datos.
- [ ] Pregunté si puedo modificar la entrada.

### 2. Ejemplos

- [ ] Escribí un ejemplo normal y lo resolví a mano.
- [ ] Escribí un ejemplo límite.
- [ ] Verifiqué que entendí el formato exacto de salida.

### 3. Diseño

- [ ] Propuse una solución de fuerza bruta y su complejidad.
- [ ] Identifiqué el cuello de botella.
- [ ] Propuse una mejora con un patrón conocido.
- [ ] Expliqué la idea antes de codificar.

### 4. Código

- [ ] Usé nombres claros.
- [ ] Manejé casos base.
- [ ] Evité duplicar lógica innecesariamente.
- [ ] Comprobé índices y valores `null`.
- [ ] Escribí código que compila mentalmente, sin depender del IDE.

### 5. Pruebas

- [ ] Ejecuté el ejemplo principal.
- [ ] Probé un caso vacío.
- [ ] Probé un caso de un solo elemento.
- [ ] Probé duplicados o negativos si aplica.
- [ ] Corregí errores explicando qué falló.

### 6. Cierre

- [ ] Dije la complejidad temporal y espacial.
- [ ] Mencioné trade-offs.
- [ ] Expliqué qué haría con más tiempo o más datos.
- [ ] Dejé claro que la solución funciona y por qué.

---

## Frases útiles para comunicar

- “Déjame repetir el problema para confirmar que lo entendí.”
- “Antes de codificar, voy a pensar en la fuerza bruta y luego optimizar.”
- “Esta solución sería O(n²); creo que puedo bajarla a O(n) usando un mapa.”
- “Voy a comprobar un caso límite antes de seguir.”
- “Asumo que la entrada no es `null`; ¿es correcto?”
- “No estoy seguro de este detalle; lo resolvería así y lo verificaría con pruebas.”
- “La complejidad temporal es O(n) y la espacial es O(n) por el mapa auxiliar.”
- “Si la memoria fuera un problema, podría intentar una versión con dos punteros.”

---

## Plan de 21 días

Duración sugerida por sesión: **60–90 minutos**. Descansa un día a la semana y
usa ese tiempo para repasar tarjetas o teoría.

| Día | Reto | Guía / repaso |
|-----|------|----------------|
| 1 | 01 — Two Sum | [Cómo practicar](01_como_practicar.md) + [Nivel 1](02_nivel1_facil.md) |
| 2 | 02 — Valid Palindrome | Nivel 1 |
| 3 | 03 — Valid Anagram | Nivel 1 |
| 4 | 04 — Reverse Linked List | Nivel 1 |
| 5 | 05 — Remove Duplicates | Nivel 1 + autoevaluación |
| 6 | 06 — Maximum Subarray | [Nivel 2](03_nivel2_intermedio.md) |
| 7 | 07 — Group Anagrams | Nivel 2 |
| 8 | 08 — Valid Parentheses | Nivel 2 |
| 9 | 09 — Longest Substring | Nivel 2 |
| 10 | 10 — Level Order Traversal | Nivel 2 + autoevaluación |
| 11 | 11 — Number of Islands | [Nivel 3](04_nivel3_dificil.md) |
| 12 | 12 — Coin Change | Nivel 3 |
| 13 | 13 — LRU Cache | Nivel 3 |
| 14 | 14 — Course Schedule | Nivel 3 |
| 15 | 15 — Merge k Sorted Lists | Nivel 3 + autoevaluación |
| 16 | 16 — Trapping Rain Water | [Nivel 4](05_nivel4_experto.md) |
| 17 | 17 — Median of Two Sorted Arrays | Nivel 4 |
| 18 | 18 — Serialize/Deserialize Tree | Nivel 4 |
| 19 | 19 — Productor-Consumidor | Nivel 4 + [Teoría Java](07_java_teoria.md) |
| 20 | 20 — Thread-safe Singleton | Nivel 4 + autoevaluación |
| 21 | Simulacro completo | Checklist + repaso de fallos |

### Cómo usar cada día

1. **10 min:** repasa el reto del día anterior desde tu ficha.
2. **50–60 min:** resuelve el reto nuevo sin mirar la solución.
3. **10 min:** añade casos límite y ejecuta pruebas.
4. **5 min:** escribe tu ficha de repaso.

### Repaso espaciado

- Si un reto te costó, repítelo el día 3 y el día 7.
- Si lo resolviste con ayuda, no cuenta como completado: vuelve a hacerlo desde
  cero.
- Si lo resolviste rápido, intenta una segunda solución o mejora la complejidad
  espacial.

---

## Simulacro de entrevista

Hazlo con un cronómetro y, si puedes, con otra persona.

### Formato (45 min)

1. **5 min:** explica el problema y haz preguntas.
2. **10 min:** diseña la solución y di la complejidad.
3. **20 min:** codifica sin autocompletado.
4. **5 min:** prueba casos límite.
5. **5 min:** explica trade-offs y preguntas finales.

### Criterios de evaluación

- ¿Entendió el problema antes de codificar?
- ¿Propuso fuerza bruta y luego optimizó?
- ¿El código es correcto y legible?
- ¿Probó casos límite?
- ¿Explicó la complejidad?
- ¿Comunicó dudas y supuestos?
- ¿Mantuvo la calma ante un error?

### Después del simulacro

- [ ] Anota los errores por categoría: comprensión, algoritmo, código, pruebas,
      comunicación.
- [ ] Repite el reto en 48 horas.
- [ ] Añade el patrón fallado a tu lista de repaso.

---

## Señales de alerta

Si detectas alguna de estas, corrígela antes de la entrevista:

- Empiezas a codificar sin entender la entrada y la salida.
- No pruebas nada hasta el final.
- Te bloqueas si no sale la solución óptima.
- No puedes explicar por qué tu código funciona.
- Ignoras casos vacíos, negativos o duplicados.
- Usas una estructura de datos sin saber su complejidad.
- No comunicas tus supuestos.
- Te quedas callado durante mucho tiempo.

---

## Plantilla de seguimiento

Copia esta tabla en un archivo propio y actualízala:

| Reto | Fecha 1 | Resultado | Fecha 2 | Resultado | Complejidad | Notas |
|------|---------|-----------|---------|-----------|-------------|-------|
| 01 | | | | | | |
| 02 | | | | | | |
| 03 | | | | | | |
| ... | | | | | | |

Con constancia, el objetivo no es memorizar soluciones, sino reconocer patrones
y explicar decisiones con seguridad.
