package co.edu.uniquindio;

import java.math.BigInteger;
import java.util.Scanner;

public class Wilson {

    /**
     * Algoritmo de Wilson para verificar primalidad
     * Basado en el Teorema de Wilson: p es primo ⟺ (p-1)! ≡ -1 (mod p)
     * @param numero número a verificar
     */
    public static void determinarNumeroPrimoWilson(int numero) {
        // Casos especiales
        if (numero <= 1) {
            System.out.println("No es primo");
            return;
        }
        if (numero == 2) {
            System.out.println("Es primo");
            return;
        }
        if (numero % 2 == 0) {
            System.out.println("No es primo (es par)");
            return;
        }

        // Verificar si es práctico calcular el factorial
        if (numero > 20) {
            System.out.println("Número demasiado grande para Wilson práctico (usando verificación alternativa)");
            determinarNumeroPrimoWilsonOptimizado(numero);
            return;
        }

        // Calcular (numero-1)! mod numero
        long factorial = calcularFactorialModular(numero - 1, numero);

        // Aplicar teorema de Wilson: p es primo ⟺ (p-1)! ≡ -1 (mod p)
        long esperado = (numero - 1) % numero; // Esto es -1 mod numero

        if (factorial == esperado) {
            System.out.println("Es primo según Wilson");
        } else {
            System.out.println("No es primo según Wilson");
        }

        // Mostrar detalles del cálculo
        System.out.println("  (" + (numero-1) + ")! mod " + numero + " = " + factorial);
        System.out.println("  -1 mod " + numero + " = " + esperado);
    }

    /**
     * Versión optimizada de Wilson para números más grandes
     * Usa propiedades matemáticas para evitar calcular factoriales enormes
     */
    private static void determinarNumeroPrimoWilsonOptimizado(int numero) {
        // Para números grandes, usamos el hecho de que si n es compuesto,
        // entonces (n-1)! ≡ 0 (mod n) en la mayoría de casos

        if (numero <= 1) {
            System.out.println("No es primo");
            return;
        }

        // Verificación rápida: si n tiene un divisor pequeño
        for (int i = 2; i * i <= numero; i++) {
            if (numero % i == 0) {
                // n es compuesto, por lo tanto (n-1)! contiene el factor i
                // y también n/i (si es diferente), así que (n-1)! ≡ 0 (mod n)
                System.out.println("No es primo según Wilson (tiene divisor " + i + ")");
                System.out.println("  Por tanto, (" + (numero-1) + ")! ≡ 0 (mod " + numero + ") ≠ -1");
                return;
            }
        }

        // Si llegamos aquí, n podría ser primo
        System.out.println("Es probablemente primo según Wilson");
        System.out.println("  (Verificación completa requiere calcular (" + (numero-1) + ")!)");
    }

    /**
     * Calcula n! mod m de forma eficiente
     */
    private static long calcularFactorialModular(int n, int m) {
        if (n >= m && m > 1) {
            // Si n ≥ m, entonces n! contiene m como factor, así que n! ≡ 0 (mod m)
            return 0;
        }

        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado = (resultado * i) % m;

            // Optimización: si el resultado es 0, no necesitamos continuar
            if (resultado == 0) {
                return 0;
            }
        }

        return resultado;
    }
}