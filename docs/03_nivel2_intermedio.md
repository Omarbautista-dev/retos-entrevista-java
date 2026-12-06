# Nivel 2 — Intermedio

**Objetivo del nivel:** reconocer patrones clásicos: Kadane, ventana
deslizante, pila, HashMap como clave canónica y BFS en árboles.

Al terminar este nivel deberías poder:

- Identificar cuándo una ventana deslizante reduce un O(n²) a O(n).
- Usar una pila para validar estructuras anidadas.
- Recorrer un árbol por niveles con una cola.
- Diseñar una clave de HashMap a partir de un objeto o cadena.
- Mantener el estado correcto en un algoritmo de un solo recorrido.

---

## Reto 06 — Maximum Subarray

Archivo: [`Reto06_MaximumSubarray.java`](../src/entrevista/nivel2/Reto06_MaximumSubarray.java)

### Objetivo de aprendizaje

Aplicar el algoritmo de Kadane y entender por qué funciona con negativos.

### Preguntas guía

- Si voy por la posición `i`, ¿me conviene arrastrar la suma anterior o empezar
  de cero en `nums[i]`?
- ¿Qué dos valores necesito mantener mientras recorro?
- ¿Qué pasa si todos los números son negativos?
- ¿Por qué no puedo inicializar la mejor suma en 0?

### Enfoque conceptual

Mantén la mejor suma que termina en la posición actual y la mejor suma global.
En cada paso, la suma local es el máximo entre `nums[i]` y `sumaLocal + nums[i]`.
Luego actualiza la mejor global.

### Casos límite

- Todos negativos: la respuesta es el mayor negativo, no 0.
- Un solo elemento.
- Ceros intercalados.
- El mejor subarreglo está al inicio, en medio o al final.
- Arreglo con un único positivo rodeado de negativos.

### Complejidad objetivo

- Tiempo: O(n).
- Espacio: O(1).

### Errores comunes

- Inicializar en 0 y devolver 0 para un arreglo de negativos.
- Reiniciar la suma local en cada paso sin comparar.
- Confundir subarreglo contiguo con subsecuencia.
- No actualizar la mejor global después de cada paso.

---

## Reto 07 — Group Anagrams

Archivo: [`Reto07_GroupAnagrams.java`](../src/entrevista/nivel2/Reto07_GroupAnagrams.java)

### Objetivo de aprendizaje

Diseñar una clave canónica para agrupar elementos equivalentes.

### Preguntas guía

- ¿Qué tienen en común dos anagramas?
- ¿Qué representación de la palabra es idéntica para todos sus anagramas?
- ¿Puedo usar esa representación como clave de un `HashMap`?
- ¿Qué cuesta ordenar cada palabra?
- ¿Puedo construir la clave sin ordenar?

### Enfoque conceptual

Agrupa en un `HashMap` donde la clave identifica el conjunto de letras. La
opción más directa es ordenar las letras de cada palabra. Otra opción es usar
un arreglo de frecuencias convertido en una representación estable.

### Casos límite

- Cadenas vacías.
- Varias cadenas vacías.
- Una sola palabra.
- Palabras con letras repetidas.
- Palabras de longitudes distintas.
- No asumir que los grupos vienen en un orden concreto.

### Complejidad objetivo

- Ordenando cada palabra: O(n · k log k), donde k es la longitud máxima.
- Con conteo de frecuencias: O(n · k).
- Espacio: O(n · k) para almacenar las cadenas.

### Errores comunes

- Usar solo la longitud como clave.
- Usar un `HashSet` de letras y perder las frecuencias.
- Asumir que el orden de los grupos importa.
- Mutar las cadenas originales sin necesidad.

---

## Reto 08 — Valid Parentheses

Archivo: [`Reto08_ValidParentheses.java`](../src/entrevista/nivel2/Reto08_ValidParentheses.java)

### Objetivo de aprendizaje

Usar una pila para validar estructuras anidadas.

### Preguntas guía

- ¿Qué símbolo debe cerrarse primero?
- ¿Dónde guardo los símbolos abiertos?
- ¿Qué compruebo al encontrar un cierre?
- ¿Qué debe pasar al terminar de recorrer la cadena?
- ¿Qué pasa con una cadena de longitud impar?

### Enfoque conceptual

Recorre la cadena. Al abrir un símbolo, apílalo (o apila el cierre esperado).
Al cerrar, verifica que la cima coincida y despílala. Al final, la pila debe
estar vacía. Si intentas desapilar una pila vacía, la cadena es inválida.

### Casos límite

- Cadena vacía.
- Solo aperturas.
- Solo cierres.
- Cierres del tipo incorrecto.
- Anidación correcta e incorrecta.
- Longitud impar.

### Complejidad objetivo

- Tiempo: O(n).
- Espacio: O(n) en el peor caso.

### Errores comunes

- No comprobar si la pila está vacía antes de `pop`.
- Olvidar verificar que la pila quede vacía al final.
- Validar solo un tipo de paréntesis.
- Usar una cola en lugar de una pila.

---

## Reto 09 — Longest Substring Without Repeating Characters

Archivo: [`Reto09_LongestSubstringWithoutRepeatingCharacters.java`](../src/entrevista/nivel2/Reto09_LongestSubstringWithoutRepeatingCharacters.java)

### Objetivo de aprendizaje

Aplicar ventana deslizante con un mapa de última posición.

### Preguntas guía

- ¿Qué representa la ventana actual?
- ¿Qué hago cuando encuentro un carácter repetido?
- ¿Debo mover el inicio de la ventana a la posición del repetido o a la
  siguiente?
- ¿Por qué el inicio nunca debe retroceder?
- ¿Qué guardo: un conjunto de caracteres o su última posición?

### Enfoque conceptual

Mantén un inicio de ventana y la última posición vista de cada carácter. Al
avanzar el final, si el carácter ya apareció dentro de la ventana actual,
mueve el inicio a `max(inicio, ultimaPosicion + 1)`. Actualiza la longitud
máxima en cada paso.

### Casos límite

- Cadena vacía.
- Un solo carácter.
- Todos los caracteres iguales.
- Repetición no contigua, como `"abba"`.
- Espacios y símbolos.
- Caracteres Unicode si generalizas.

### Complejidad objetivo

- Tiempo: O(n).
- Espacio: O(min(n, tamaño del alfabeto)).

### Errores comunes

- Mover el inicio hacia atrás en `"abba"`.
- Usar un `HashSet` y eliminar caracteres de forma incorrecta.
- Olvidar actualizar el máximo después de cada paso.
- Reiniciar la ventana entera al encontrar un repetido.

---

## Reto 10 — Binary Tree Level Order Traversal

Archivo: [`Reto10_BinaryTreeLevelOrderTraversal.java`](../src/entrevista/nivel2/Reto10_BinaryTreeLevelOrderTraversal.java)

### Objetivo de aprendizaje

Recorrer un árbol por niveles con BFS y agrupar resultados.

### Preguntas guía

- ¿Qué estructura de datos procesa los nodos en orden de descubrimiento?
- ¿Cómo sé cuántos nodos pertenecen al nivel actual?
- ¿Qué hago con los hijos `null`?
- ¿Qué devuelvo para un árbol vacío?
- ¿Cómo cambiaría si quisiera el recorrido en zigzag?

### Enfoque conceptual

Usa una cola. Al empezar cada nivel, guarda el tamaño actual de la cola. Procesa
exactamente esa cantidad de nodos, añade sus hijos no nulos y guarda los valores
en una lista del nivel. Repite hasta vaciar la cola.

### Casos límite

- Árbol vacío.
- Un solo nodo.
- Árbol completamente sesgado a izquierda o derecha.
- Árbol completo.
- Nodos con un solo hijo.

### Complejidad objetivo

- Tiempo: O(n).
- Espacio: O(n) en el peor caso, por la cola.

### Errores comunes

- Recorrer la cola sin fijar el tamaño del nivel y mezclar niveles.
- Añadir `null` a la cola.
- Devolver una lista plana en lugar de listas por nivel.
- Usar DFS sin controlar la profundidad del nivel.

---

## Autoevaluación del nivel

- [ ] Reconozco cuándo aplicar Kadane.
- [ ] Puedo explicar la diferencia entre ventana fija y ventana variable.
- [ ] Sé diseñar claves de HashMap sin colisiones lógicas.
- [ ] Implemento BFS con control del nivel actual.
- [ ] Mis soluciones son O(n) o cercanas, no O(n²) innecesarias.
