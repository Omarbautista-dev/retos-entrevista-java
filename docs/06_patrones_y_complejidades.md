# Patrones y complejidades

Esta guía es una chuleta para reconocer técnicas y justificar tu solución en
una entrevista. No sustituye la práctica: úsala cuando no sepas por dónde
empezar o cuando quieras comparar enfoques.

## 1. HashMap: complemento y frecuencias

**Cuándo usarlo**

- Necesitas recordar si un valor ya apareció.
- Buscas un complemento: `target - x`.
- Necesitas contar ocurrencias.
- Quieres agrupar por una clave canónica.

**Idea**

```text
para cada elemento x:
    si el mapa contiene la información que busco:
        responder
    guardar información de x
```

**Complejidad**

- Tiempo: O(n) promedio.
- Espacio: O(n).

**Retos relacionados:** 01, 03, 07, 09, 13.

**Errores típicos**

- Guardar antes de buscar cuando no puedes reutilizar el mismo elemento.
- Usar un valor mutable como clave.
- Asumir que el orden de iteración es estable.

---

## 2. Dos punteros

**Cuándo usarlo**

- Arreglo o cadena ordenada.
- Comparar extremos.
- Eliminar elementos en el sitio.
- Encontrar pares o invertir.

**Idea**

```text
izquierda = 0
derecha = n - 1
mientras izquierda < derecha:
    decidir qué puntero mover según la condición
```

**Complejidad**

- Tiempo: O(n).
- Espacio: O(1).

**Retos relacionados:** 02, 05, 16.

**Errores típicos**

- No mover ningún puntero y entrar en bucle infinito.
- Mover ambos cuando solo corresponde uno.
- Salirse de los límites.
- No definir claramente qué representa cada puntero.

---

## 3. Ventana deslizante

**Cuándo usarlo**

- Subarreglo o subcadena contigua.
- Buscas máximo, mínimo, longitud o suma.
- La condición se puede mantener al añadir/quitar elementos.

**Idea**

```text
inicio = 0
para fin desde 0 hasta n - 1:
    añadir nums[fin] al estado
    mientras la ventana sea inválida:
        quitar nums[inicio]
        inicio++
    actualizar respuesta
```

**Complejidad**

- Tiempo: O(n), porque cada elemento entra y sale como máximo una vez.
- Espacio: depende del estado auxiliar.

**Retos relacionados:** 06, 09.

**Errores típicos**

- Mover el inicio hacia atrás.
- Recalcular la ventana desde cero en cada paso.
- No actualizar la respuesta después de ajustar la ventana.
- Usar `if` cuando la ventana puede necesitar varios ajustes.

---

## 4. Pila

**Cuándo usarlo**

- Estructuras anidadas.
- Validar paréntesis o etiquetas.
- Siguiente mayor/menor.
- Deshacer, historial o evaluación de expresiones.

**Idea**

```text
para cada elemento:
    mientras la pila no esté vacía y se cumpla una condición:
        procesar la cima
    apilar el elemento actual
```

**Complejidad**

- Tiempo: O(n).
- Espacio: O(n).

**Retos relacionados:** 08, 16 (variante con pila).

**Errores típicos**

- Hacer `pop` sin comprobar si está vacía.
- No vaciar o validar la pila al final.
- Usar una cola cuando el orden debe ser LIFO.

---

## 5. BFS y DFS

**BFS**

- Usa una cola.
- Explora por niveles.
- Encuentra el camino más corto en grafos no ponderados.
- Retos: 10, 11, 14 (Kahn).

```text
cola = [inicio]
visitados = {inicio}
mientras la cola no esté vacía:
    nodo = cola.quitar()
    para cada vecino no visitado:
        visitados.add(vecino)
        cola.add(vecino)
```

**DFS**

- Usa recursión o una pila explícita.
- Explora en profundidad.
- Sirve para componentes conectados, ciclos y backtracking.
- Retos: 11, 14 (detección de ciclos).

```text
dfs(nodo):
    si nodo está visitado: return
    marcar visitado
    para cada vecino:
        dfs(vecino)
```

**Complejidad**

- Tiempo: O(V + E) en grafos.
- Espacio: O(V) para visitados y cola/pila.

**Errores típicos**

- Marcar visitado después de encolar en BFS.
- No comprobar límites en cuadrículas.
- Recursión demasiado profunda.
- Confundir grafos dirigidos y no dirigidos.

---

## 6. Búsqueda binaria

**Cuándo usarla**

- Arreglo ordenado.
- Buscas un valor o una posición.
- Puedes descartar la mitad del espacio de búsqueda.
- Buscas sobre una condición monótona (no solo sobre un arreglo).

**Plantilla clásica**

```text
izquierda = 0
derecha = n - 1
mientras izquierda <= derecha:
    medio = izquierda + (derecha - izquierda) / 2
    si arreglo[medio] == objetivo: return medio
    si arreglo[medio] < objetivo:
        izquierda = medio + 1
    si no:
        derecha = medio - 1
return -1
```

**Complejidad**

- Tiempo: O(log n).
- Espacio: O(1) iterativa.

**Retos relacionados:** 17.

**Errores típicos**

- Desbordar `(izquierda + derecha) / 2` con enteros grandes.
- No decidir si el rango es inclusivo o exclusivo.
- Bucles infinitos por no mover los límites.
- Aplicarla sobre datos no ordenados ni monótonos.

---

## 7. Programación dinámica

**Cuándo usarla**

- Subproblemas superpuestos.
- Subestructura óptima.
- Contar formas, minimizar coste o maximizar beneficio.

**Pasos**

1. Define el estado: ¿qué significa `dp[i]` o `dp[i][j]`?
2. Define el caso base.
3. Define la transición.
4. Define el orden de cálculo.
5. Identifica la respuesta.
6. Optimiza espacio si solo necesitas la fila anterior.

**Ejemplo conceptual**

```text
dp[0] = caso base
para i desde 1 hasta n:
    dp[i] = mejor(dp[i - 1], dp[i - 2] + valor[i])
```

**Complejidad**

- Depende del número de estados y transiciones.
- Suele ser O(estados × transiciones).

**Retos relacionados:** 06 (Kadane), 12, 16 (máximos acumulados).

**Errores típicos**

- Empezar a codificar sin definir el estado.
- Olvidar casos base.
- Recursión sin memoización.
- Calcular estados en un orden incorrecto.
- Usar `int` cuando la suma puede desbordar.

---

## 8. Heap / PriorityQueue

**Cuándo usarlo**

- Necesitas el mínimo o máximo repetidamente.
- Fusionar k fuentes ordenadas.
- Top K elementos.
- Planificación por prioridad.

**Idea**

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
minHeap.add(valor);
int menor = minHeap.poll();
```

Para un max-heap:

```java
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
```

**Complejidad**

- Insertar: O(log n).
- Extraer: O(log n).
- Consultar la cima: O(1).
- Espacio: O(n).

**Retos relacionados:** 15.

**Errores típicos**

- Usar el comparador invertido.
- Añadir `null`.
- Creer que iterar el heap devuelve orden.
- No insertar el siguiente elemento de una fuente.

---

## 9. Listas enlazadas

**Cuándo usarlas**

- Inserción/eliminación frecuente en posiciones conocidas.
- Problemas de punteros y reverse.
- Diseño de cachés con lista doble.

**Técnicas**

- Nodo dummy para simplificar inserciones.
- Dos punteros para detectar ciclos o encontrar el medio.
- Guardar `next` antes de modificar enlaces.
- Centinelas en listas dobles.

**Complejidad**

- Acceso por índice: O(n).
- Insertar/eliminar con referencia al nodo: O(1).
- Espacio: O(n).

**Retos relacionados:** 04, 13, 15.

**Errores típicos**

- Perder la referencia al resto de la lista.
- Crear ciclos.
- Devolver la cabeza equivocada.
- No manejar lista vacía.

---

## 10. Concurrencia

**Conceptos clave**

- Un hilo comparte memoria; necesita sincronización para datos mutables.
- `synchronized` protege un monitor y garantiza exclusión mutua.
- `volatile` garantiza visibilidad y orden, pero no atomicidad.
- `wait` libera el monitor; `sleep` no.
- `notifyAll` despierta a todos los que esperan; `notify` solo a uno.
- `ExecutorService` administra un pool de hilos.
- `ConcurrentHashMap` y las clases atómicas evitan bloqueos innecesarios.

**Plantilla de espera**

```java
synchronized (lock) {
    while (!condicion) {
        lock.wait();
    }
    // trabajar
    lock.notifyAll();
}
```

**Retos relacionados:** 19, 20.

**Errores típicos**

- Usar `if` en lugar de `while`.
- Olvidar `notifyAll`.
- Hacer trabajo lento con el lock tomado.
- Adquirir locks en órdenes distintos y provocar deadlock.
- Usar `volatile` para operaciones no atómicas.

---

# Complejidades

## Tabla de referencia

| Complejidad | Nombre | Ejemplo típico |
|-------------|--------|----------------|
| O(1) | Constante | Acceso a un arreglo por índice, `HashMap.get`. |
| O(log n) | Logarítmica | Búsqueda binaria, operaciones de heap. |
| O(n) | Lineal | Recorrer un arreglo o una lista. |
| O(n log n) | Cuasilineal | Ordenar con `Arrays.sort`. |
| O(n²) | Cuadrática | Doble bucle sobre todos los pares. |
| O(2ⁿ) | Exponencial | Subconjuntos, recursión sin memoización. |
| O(n!) | Factorial | Permutaciones. |

## Cómo analizar tu código

1. **Bucles simples:** O(n).
2. **Bucles anidados:** multiplica sus tamaños.
3. **Bucle con división:** O(log n).
4. **Recursión:** árbol de llamadas o teorema maestro.
5. **Ordenar dentro de un bucle:** suele dominar O(n log n).
6. **Estructuras auxiliares:** suman espacio.

## Complejidades de colecciones Java

| Operación | ArrayList | LinkedList | HashMap | TreeMap | HashSet | PriorityQueue |
|-----------|-----------|------------|---------|---------|---------|---------------|
| Acceso por índice | O(1) | O(n) | — | — | — | — |
| Búsqueda | O(n) | O(n) | O(1)* | O(log n) | O(1)* | O(n) |
| Inserción al final | O(1) amortizado | O(1) | O(1)* | O(log n) | O(1)* | O(log n) |
| Inserción al inicio | O(n) | O(1) | — | — | — | — |
| Eliminación | O(n) | O(1) con nodo | O(1)* | O(log n) | O(1)* | O(log n) |
| Obtener mínimo | O(n) | O(n) | — | O(log n) | — | O(1) |

\* Promedio. En el peor caso, `HashMap`/`HashSet` pueden degradarse a O(n) si
hay muchas colisiones, aunque Java 8+ convierte cubetas grandes en árboles.

## Espacio: preguntas que debes hacerte

- ¿Estoy creando una estructura auxiliar del tamaño de la entrada?
- ¿Puedo modificar la entrada para ahorrar memoria?
- ¿La recursión usa espacio de pila?
- ¿La cadena o el arreglo de salida cuenta como espacio?
- ¿El entrevistador considera el espacio de la salida?

## Cómo responder en la entrevista

En lugar de decir solo “es O(n)”, explica:

> “Recorro la entrada una vez, y cada operación de HashMap es O(1) promedio.
> Por eso el tiempo es O(n) y el espacio es O(n) por el mapa auxiliar.”

Eso demuestra que entiendes el porqué, no solo la etiqueta.
