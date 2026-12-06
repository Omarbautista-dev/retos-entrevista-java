# Nivel 1 — Fácil

**Objetivo del nivel:** dominar operaciones básicas con arreglos, cadenas,
HashMap y punteros. Son los ladrillos de casi todos los problemas siguientes.

Al terminar este nivel deberías poder:

- Recorrer arreglos y cadenas sin salirte de los límites.
- Usar un `HashMap` para recordar información.
- Usar dos punteros en arreglos y cadenas.
- Manipular referencias en una lista enlazada.
- Explicar complejidad O(n) y O(1) con naturalidad.

---

## Reto 01 — Two Sum

Archivo: [`Reto01_TwoSum.java`](../src/entrevista/nivel1/Reto01_TwoSum.java)

### Objetivo de aprendizaje

Cambiar una búsqueda O(n²) por una búsqueda O(n) usando memoria adicional.

### Preguntas guía

- Si estoy viendo el número `x`, ¿qué otro número necesito para llegar a `target`?
- ¿Qué información debo guardar de los números que ya vi?
- ¿La clave del mapa debería ser el índice o el valor?
- ¿Debo guardar el número actual antes o después de buscar su complemento?

### Enfoque conceptual

Recorre el arreglo una sola vez. Para cada número `x`, calcula `target - x` y
pregunta si ya lo viste. Si existe, ya tienes los dos índices. Si no, guarda
`x` junto con su índice para futuras iteraciones.

### Casos límite

- Números negativos.
- Dos números iguales, por ejemplo `[3, 3]` con target `6`.
- Solución al principio o al final del arreglo.
- Target que se forma con dos valores repetidos en posiciones distintas.
- No reutilizar el mismo índice dos veces.

### Complejidad objetivo

- Tiempo: O(n).
- Espacio: O(n).

### Errores comunes

- Usar dos bucles anidados y no intentar mejorarlo.
- Guardar el índice actual antes de buscar, permitiendo usar el mismo elemento.
- Devolver los valores en lugar de los índices.
- Asumir que el arreglo está ordenado.
- Olvidar que puede haber negativos.

---

## Reto 02 — Valid Palindrome

Archivo: [`Reto02_ValidPalindrome.java`](../src/entrevista/nivel1/Reto02_ValidPalindrome.java)

### Objetivo de aprendizaje

Recorrer una cadena con dos punteros y filtrar caracteres sin crear otra cadena.

### Preguntas guía

- ¿Qué caracteres cuentan para el palíndromo?
- ¿Cómo comparo mayúsculas y minúsculas?
- ¿Qué hago si el carácter de la izquierda no es letra ni número?
- ¿Qué hago si el de la derecha no lo es?
- ¿Cuándo sé que ya terminé?

### Enfoque conceptual

Pon un puntero al inicio y otro al final. Avanza cada uno hasta encontrar un
carácter alfanumérico. Compara ambos en minúsculas. Si son distintos, no es
palíndromo. Si los punteros se cruzan, sí lo es.

### Casos límite

- Cadena vacía.
- Cadena con solo espacios o signos.
- Un único carácter.
- Mayúsculas y minúsculas mezcladas.
- Números dentro de la cadena, por ejemplo `"0P"`.
- Signos de puntuación al principio o al final.

### Complejidad objetivo

- Tiempo: O(n).
- Espacio: O(1).

### Errores comunes

- Crear una cadena limpia y luego invertirla: funciona, pero usa O(n) extra.
- No saltar caracteres no alfanuméricos en ambos lados.
- Salirse del arreglo al avanzar los punteros.
- Comparar sin normalizar mayúsculas/minúsculas.

---

## Reto 03 — Valid Anagram

Archivo: [`Reto03_ValidAnagram.java`](../src/entrevista/nivel1/Reto03_ValidAnagram.java)

### Objetivo de aprendizaje

Comparar frecuencias de caracteres y elegir la estructura adecuada.

### Preguntas guía

- Si las longitudes son distintas, ¿qué puedes responder de inmediato?
- ¿Qué necesitas saber de cada cadena para compararlas?
- ¿Te sirve un arreglo de 26 posiciones? ¿Y un `HashMap`?
- ¿Qué diferencia hay entre ordenar y contar?

### Enfoque conceptual

Cuenta cuántas veces aparece cada letra en la primera cadena y resta las
apariciones de la segunda. Si al final todas las cuentas quedan en cero, son
anagramas. También funciona ordenar ambas cadenas y compararlas, pero es más
costoso.

### Casos límite

- Ambas vacías.
- Longitudes distintas.
- Mismas letras con frecuencias distintas, por ejemplo `"aacc"` y `"ccac"`.
- Letras repetidas.
- Caracteres fuera de `a-z` si decides generalizar.

### Complejidad objetivo

- Con conteo: O(n) tiempo y O(1) espacio para alfabeto fijo.
- Con ordenamiento: O(n log n) tiempo.

### Errores comunes

- No comparar longitudes primero.
- Usar un `HashSet` en lugar de contar frecuencias.
- Olvidar que puede haber cuentas negativas.
- Asumir que las letras están ordenadas.

---

## Reto 04 — Reverse Linked List

Archivo: [`Reto04_ReverseLinkedList.java`](../src/entrevista/nivel1/Reto04_ReverseLinkedList.java)

### Objetivo de aprendizaje

Manipular referencias sin perder el resto de la lista.

### Preguntas guía

- ¿Qué debo guardar antes de cambiar `actual.next`?
- ¿Quién será la nueva cabeza al terminar?
- ¿Qué pasa con una lista vacía?
- ¿Qué pasa con una lista de un solo nodo?
- ¿Puedo hacerlo con recursión? ¿Qué coste tiene?

### Enfoque conceptual

Iterativamente, mantén tres referencias: anterior, actual y siguiente. Guarda
el siguiente, apunta `actual.next` al anterior, avanza anterior y actual. Al
final, anterior es la nueva cabeza.

### Casos límite

- Lista vacía.
- Un solo nodo.
- Dos nodos.
- Lista muy larga: evita recursión si puede desbordar la pila.
- No crear ciclos accidentales.

### Complejidad objetivo

- Iterativo: O(n) tiempo, O(1) espacio.
- Recursivo: O(n) tiempo, O(n) espacio de pila.

### Errores comunes

- Perder la referencia a `actual.next` antes de guardarla.
- Devolver `head` en lugar de la nueva cabeza.
- Crear un ciclo al no poner `null` al final.
- Usar recursión con listas enormes sin mencionar el riesgo.

---

## Reto 05 — Remove Duplicates from Sorted Array

Archivo: [`Reto05_RemoveDuplicates.java`](../src/entrevista/nivel1/Reto05_RemoveDuplicates.java)

### Objetivo de aprendizaje

Usar punteros de lectura y escritura para modificar un arreglo en el sitio.

### Preguntas guía

- Como el arreglo está ordenado, ¿dónde están los duplicados?
- ¿Qué puntero recorre y cuál escribe?
- ¿Cuántos elementos únicos llevo?
- ¿Qué devuelvo exactamente: el arreglo, la cantidad, o ambos?
- ¿Qué pasa si el arreglo está vacío?

### Enfoque conceptual

Mantén un puntero de escritura para la última posición única y otro que recorra
el arreglo. Cuando encuentres un valor distinto al último único, escríbelo en
la siguiente posición única. Al final devuelve la cantidad de únicos.

### Casos límite

- Arreglo vacío.
- Un solo elemento.
- Todos iguales.
- Sin duplicados.
- Duplicados al inicio, en medio y al final.
- Valores negativos.

### Complejidad objetivo

- Tiempo: O(n).
- Espacio: O(1).

### Errores comunes

- Crear un arreglo nuevo: el problema pide modificarlo en el sitio.
- Devolver el índice en lugar de la cantidad.
- Empezar el puntero de escritura en 0 y perder el primer elemento.
- No manejar correctamente el caso vacío.

---

## Autoevaluación del nivel

Antes de pasar al nivel 2, comprueba:

- [ ] Resolví los 5 retos sin mirar soluciones completas.
- [ ] Puedo explicar la complejidad de cada uno.
- [ ] Añadí al menos 2 casos límite propios por reto.
- [ ] Sé cuándo usar `HashMap`, dos punteros y conteo de frecuencias.
- [ ] No tuve errores de índices en la última pasada.
