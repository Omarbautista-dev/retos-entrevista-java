# Retos de entrevista técnica en Java

Colección de **20 problemas comunes de entrevista**, ordenados de fácil a experto.
Cada reto incluye:

- Enunciado, ejemplos y restricciones en el Javadoc de la clase.
- Pistas para orientarte sin darte la solución.
- Un método `main` con casos de prueba que se ejecutan sin instalar nada.
- Un espacio marcado con `TODO` para que escribas tu implementación.

> Los tests fallan al principio: eso es normal. El objetivo es que los vayas
> poniendo en verde a medida que implementas cada método.

---

## Guías de estudio

En [`docs/`](docs/00_INDICE.md) encontrarás material de apoyo:

- [Cómo practicar](docs/01_como_practicar.md): método de sesión, repaso y reglas.
- [Nivel 1 — Fácil](docs/02_nivel1_facil.md): fundamentos y primeros patrones.
- [Nivel 2 — Intermedio](docs/03_nivel2_intermedio.md): ventanas, pilas, BFS.
- [Nivel 3 — Difícil](docs/04_nivel3_dificil.md): grafos, DP, diseño y heaps.
- [Nivel 4 — Experto](docs/05_nivel4_experto.md): optimización y concurrencia.
- [Patrones y complejidades](docs/06_patrones_y_complejidades.md): chuleta de técnicas y Big-O.
- [Teoría Java](docs/07_java_teoria.md): preguntas conceptuales frecuentes.
- [Checklist y plan de 21 días](docs/08_checklist_y_plan.md): organización y simulacros.

Las guías dan pistas, preguntas y criterios, pero no las soluciones completas.

---

## Cómo ejecutar un reto

### Desde IntelliJ IDEA

1. Abre el archivo del reto, por ejemplo `src/entrevista/nivel1/Reto01_TwoSum.java`.
2. Haz clic en el botón verde de `main` o usa `Ctrl + Shift + F10`.
3. Lee la salida: cada caso aparece como `[OK]` o `[FALLO]`.

### Desde la terminal

Desde la raíz del proyecto:

```bash
# Compilar todo
mkdir -p out
find src -name "*.java" -print0 | xargs -0 javac -d out

# Ejecutar un reto
java -cp out entrevista.nivel1.Reto01_TwoSum
```

---

## Índice de retos

### Nivel 1 — Fácil

> Guía: [Nivel 1 — Fácil](docs/02_nivel1_facil.md)

| # | Reto | Temas | Tiempo sugerido |
|---|------|-------|-----------------|
| 01 | [Two Sum](src/entrevista/nivel1/Reto01_TwoSum.java) | Arreglos, HashMap | 10 min |
| 02 | [Valid Palindrome](src/entrevista/nivel1/Reto02_ValidPalindrome.java) | Strings, dos punteros | 10 min |
| 03 | [Valid Anagram](src/entrevista/nivel1/Reto03_ValidAnagram.java) | Strings, conteo de frecuencias | 10 min |
| 04 | [Reverse Linked List](src/entrevista/nivel1/Reto04_ReverseLinkedList.java) | Listas enlazadas, punteros | 15 min |
| 05 | [Remove Duplicates from Sorted Array](src/entrevista/nivel1/Reto05_RemoveDuplicates.java) | Arreglos, dos punteros | 15 min |

### Nivel 2 — Intermedio

> Guía: [Nivel 2 — Intermedio](docs/03_nivel2_intermedio.md)

| # | Reto | Temas | Tiempo sugerido |
|---|------|-------|-----------------|
| 06 | [Maximum Subarray](src/entrevista/nivel2/Reto06_MaximumSubarray.java) | Algoritmo de Kadane, DP | 15 min |
| 07 | [Group Anagrams](src/entrevista/nivel2/Reto07_GroupAnagrams.java) | HashMap, strings | 20 min |
| 08 | [Valid Parentheses](src/entrevista/nivel2/Reto08_ValidParentheses.java) | Pila / Stack | 15 min |
| 09 | [Longest Substring Without Repeating Characters](src/entrevista/nivel2/Reto09_LongestSubstringWithoutRepeatingCharacters.java) | Ventana deslizante | 25 min |
| 10 | [Binary Tree Level Order Traversal](src/entrevista/nivel2/Reto10_BinaryTreeLevelOrderTraversal.java) | Árboles, BFS, colas | 20 min |

### Nivel 3 — Difícil

> Guía: [Nivel 3 — Difícil](docs/04_nivel3_dificil.md)

| # | Reto | Temas | Tiempo sugerido |
|---|------|-------|-----------------|
| 11 | [Number of Islands](src/entrevista/nivel3/Reto11_NumberOfIslands.java) | Grafos, DFS/BFS, matrices | 30 min |
| 12 | [Coin Change](src/entrevista/nivel3/Reto12_CoinChange.java) | Programación dinámica | 30 min |
| 13 | [LRU Cache](src/entrevista/nivel3/Reto13_LRUCache.java) | Diseño, HashMap + lista doble | 40 min |
| 14 | [Course Schedule](src/entrevista/nivel3/Reto14_CourseSchedule.java) | Grafos, detección de ciclos, topológico | 35 min |
| 15 | [Merge k Sorted Lists](src/entrevista/nivel3/Reto15_MergeKSortedLists.java) | Listas enlazadas, PriorityQueue | 30 min |

### Nivel 4 — Experto

> Guía: [Nivel 4 — Experto](docs/05_nivel4_experto.md)

| # | Reto | Temas | Tiempo sugerido |
|---|------|-------|-----------------|
| 16 | [Trapping Rain Water](src/entrevista/nivel4/Reto16_TrappingRainWater.java) | Dos punteros, optimización | 40 min |
| 17 | [Median of Two Sorted Arrays](src/entrevista/nivel4/Reto17_MedianOfTwoSortedArrays.java) | Búsqueda binaria avanzada | 45 min |
| 18 | [Serialize and Deserialize Binary Tree](src/entrevista/nivel4/Reto18_SerializeDeserializeBinaryTree.java) | Árboles, diseño de formato | 45 min |
| 19 | [Productor-Consumidor](src/entrevista/nivel4/Reto19_ProductorConsumidor.java) | Concurrencia, wait/notify | 40 min |
| 20 | [Thread-safe Singleton](src/entrevista/nivel4/Reto20_ThreadSafeSingleton.java) | Concurrencia, patrones de diseño | 30 min |

---

## Cómo aprovechar la práctica

1. **Intenta resolver sin ver pistas.** Lee el Javadoc, piensa en la complejidad y escribe tu solución.
2. **Ejecuta los tests.** Si algo falla, revisa el caso concreto que muestra el runner.
3. **Añade tus propios casos límite.** Arreglos vacíos, un solo elemento, negativos, duplicados, etc.
4. **Explica tu solución en voz alta.** En una entrevista importa tanto el código como el razonamiento.
5. **Analiza complejidad.** Al terminar, di la complejidad temporal y espacial de tu solución.

### Preguntas que conviene responder al final de cada reto

- ¿Cuál es la complejidad temporal y espacial?
- ¿Qué casos límite probé?
- ¿Qué haría si la entrada fuera enorme o no cupiera en memoria?
- ¿Hay una solución más simple de mantener, aunque sea un poco más lenta?
- ¿Cómo cambiaría el problema si los datos fueran concurrentes?

---

## Estructura del proyecto

```text
src/
└── entrevista/
    ├── TestRunner.java          # Runner de pruebas sin dependencias
    ├── nivel1/                  # Retos fáciles
    ├── nivel2/                  # Retos intermedios
    ├── nivel3/                  # Retos difíciles
    └── nivel4/                  # Retos expertos
```

No se incluyen soluciones para que puedas practicar de verdad. Si te bloqueas,
usa las pistas del Javadoc y los casos de prueba como guía.
