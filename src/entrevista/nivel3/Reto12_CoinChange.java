package entrevista.nivel3;

import entrevista.TestRunner;

/**
 * RETO 12 - Coin Change (Difícil)
 *
 * Dado un arreglo de monedas con denominaciones y un amount, devuelve el
 * mínimo número de monedas necesario para sumar exactamente amount.
 * Si no es posible, devuelve -1. Puedes usar cada moneda infinitas veces.
 *
 * Ejemplos:
 *  coinChange([1, 2, 5], 11) -> 3   (5 + 5 + 1)
 *  coinChange([2], 3)        -> -1
 *  coinChange([1], 0)        -> 0
 *
 * Pistas:
 *  - Programación dinámica: dp[i] = mínimo de monedas para sumar i.
 *  - dp[0] = 0 y el resto se inicializa con un valor "infinito".
 *  - Para cada cantidad i, prueba cada moneda: dp[i] = min(dp[i], dp[i - moneda] + 1).
 *
 * Preguntas típicas de entrevista:
 *  - ¿Cuál es la complejidad temporal y espacial?
 *  - ¿Cómo cambiaría si quieres contar combinaciones en lugar del mínimo?
 */
public class Reto12_CoinChange {

    public static int coinChange(int[] coins, int amount) {
        // TODO: implementa tu solución aquí.
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("Reto 12 - Coin Change");

        TestRunner.assertEquals("caso clásico", 3, coinChange(new int[]{1, 2, 5}, 11));
        TestRunner.assertEquals("imposible", -1, coinChange(new int[]{2}, 3));
        TestRunner.assertEquals("cantidad cero", 0, coinChange(new int[]{1}, 0));
        TestRunner.assertEquals("una moneda", 1, coinChange(new int[]{1}, 1));
        TestRunner.assertEquals(
                "denominaciones variadas",
                20,
                coinChange(new int[]{186, 419, 83, 408}, 6249));

        TestRunner.report();
    }
}
