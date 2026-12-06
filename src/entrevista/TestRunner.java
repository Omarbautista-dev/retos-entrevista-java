package entrevista;

import java.util.Arrays;
import java.util.Objects;

/**
 * Runner de pruebas mínimo, sin dependencias externas.
 *
 * Cada reto tiene un método main que ejecuta varios casos de prueba.
 * No necesitas instalar JUnit para practicar.
 */
public final class TestRunner {

    private static int correctos = 0;
    private static int fallos = 0;

    private TestRunner() {
    }

    public static void check(String nombre, boolean condicion) {
        if (condicion) {
            correctos++;
            System.out.println("  [OK]    " + nombre);
        } else {
            fallos++;
            System.out.println("  [FALLO] " + nombre);
        }
    }

    public static void assertEquals(String nombre, Object esperado, Object obtenido) {
        boolean ok = Objects.deepEquals(esperado, obtenido);
        check(nombre + "  (esperado: " + representar(esperado)
                + ", obtenido: " + representar(obtenido) + ")", ok);
    }

    public static void assertNotNull(String nombre, Object valor) {
        check(nombre + "  (no debe ser null)", valor != null);
    }

    public static void report() {
        System.out.println();
        System.out.printf("Resultado: %d correctos, %d fallos%n", correctos, fallos);
        if (fallos == 0 && correctos > 0) {
            System.out.println("¡Todo listo! Puedes probar más casos límite por tu cuenta.");
        } else {
            System.out.println("Sigue practicando: revisa los casos que fallan.");
        }
    }

    private static String representar(Object valor) {
        if (valor == null) {
            return "null";
        }
        if (valor instanceof int[]) {
            return Arrays.toString((int[]) valor);
        }
        if (valor instanceof long[]) {
            return Arrays.toString((long[]) valor);
        }
        if (valor instanceof double[]) {
            return Arrays.toString((double[]) valor);
        }
        if (valor instanceof boolean[]) {
            return Arrays.toString((boolean[]) valor);
        }
        if (valor instanceof char[]) {
            return Arrays.toString((char[]) valor);
        }
        if (valor instanceof Object[]) {
            return Arrays.deepToString((Object[]) valor);
        }
        return String.valueOf(valor);
    }
}
