package co.edu.uniquindio;

import java.util.Scanner;

public class Lehmann {

    /**
     * Prueba de Lehmann para verificar primalidad
     * Basada en el criterio de Euler: si p es primo impar, entonces
     * a^((p-1)/2) ≡ ±1 (mod p) para todo a coprimo con p
     * @param numero número a verificar
     * @param k número de iteraciones (más iteraciones = mayor precisión)
     */
    public static void determinarNumeroPrimoLehmann(int numero, int k) {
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

        System.out.println("Aplicando Prueba de Lehmann con " + k + " iteraciones:");

        // Realizar k iteraciones del test
        for (int i = 1; i <= k; i++) {
            // Generar número aleatorio a entre 2 y numero-1
            int a = 2 + (int)(Math.random() * (numero - 3));

            // Verificar si son coprimos
            int gcdValue = gcd(a, numero);
            if (gcdValue != 1) {
                System.out.println("No es primo (gcd(" + a + "," + numero + ") = " + gcdValue + ")");
                return;
            }

            // Calcular exponente: (numero-1)/2
            int exponente = (numero - 1) / 2;

            // Calcular a^((numero-1)/2) mod numero
            long resultado = modularExponentiation(a, exponente, numero);

            // Verificar criterio de Euler: resultado debe ser ±1 (mod numero)
            if (resultado != 1 && resultado != numero - 1) {
                System.out.println("No es primo (falló criterio de Euler en iteración " + i + ")");
                System.out.println("  " + a + "^" + exponente + " mod " + numero + " = " + resultado + " ≠ ±1");
                return;
            }

            // Mostrar detalles de la iteración
            String signo = (resultado == 1) ? "+1" : "-1";
            System.out.println("  Iteración " + i + ": " + a + "^" + exponente + " ≡ " + signo + " (mod " + numero + ") ✓");
        }

        System.out.println("Es probablemente primo según Lehmann");
        double probabilidadError = Math.pow(0.5, k);
        System.out.println("Probabilidad de error ≤ " + String.format("%.6f", probabilidadError) +
                " (1 en " + (int)Math.pow(2, k) + ")");
    }

    /**
     * Analiza el criterio de Euler para todos los valores coprimos
     */
    private static void analizarCriterioEulerCompleto(int n) {
        System.out.println("\nAnálisis completo del criterio de Euler para n=" + n + ":");
        System.out.println("Valores a^(" + (n-1)/2 + ") mod " + n + " para a coprimo con " + n + ":");

        int exponente = (n - 1) / 2;
        int masUno = 0, menosUno = 0, otros = 0;

        for (int a = 1; a < n; a++) {
            if (gcd(a, n) == 1) {
                long resultado = modularExponentiation(a, exponente, n);
                System.out.print(a + "→" + resultado);

                if (resultado == 1) {
                    System.out.print("(+1) ");
                    masUno++;
                } else if (resultado == n - 1) {
                    System.out.print("(-1) ");
                    menosUno++;
                } else {
                    System.out.print("(!) ");
                    otros++;
                }
            }
        }

        System.out.println("\nResumen: +1:" + masUno + ", -1:" + menosUno + ", otros:" + otros);

        if (otros == 0) {
            System.out.println("Cumple criterio de Euler → Posiblemente primo");
        } else {
            System.out.println("No cumple criterio de Euler → Definitivamente compuesto");
        }
    }



    /**
     * Calcula a^b % mod eficientemente
     */
    public static long modularExponentiation(long base, long exponent, long mod) {
        long result = 1;
        base = base % mod;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exponent >>= 1;
        }
        return result;
    }

    /**
     * Calcula el máximo común divisor
     */
    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    /**
     * Verificación simple de primalidad para comparar
     */
    private static boolean esPrimoVerificacion(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }


}