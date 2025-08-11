package co.edu.uniquindio;

import java.math.BigInteger;
import java.util.Scanner;

public class LucasLehmer {

    /**
     * Prueba de Lucas-Lehmer para números de Mersenne
     * Verifica si Mp = 2^p - 1 es primo (donde p debe ser primo)
     * @param p exponente primo para el número de Mersenne Mp = 2^p - 1
     */
    public static void determinarNumeroPrimoLucasLehmer(int p) {
        // Casos especiales
        if (p <= 1) {
            System.out.println("No es válido (p debe ser > 1)");
            return;
        }

        // Verificar si p es primo (necesario para números de Mersenne)
        if (!esPrimo(p)) {
            System.out.println("No es válido (p=" + p + " no es primo)");
            System.out.println("Los números de Mersenne requieren exponente primo");
            return;
        }

        // Caso especial: M2 = 2^2 - 1 = 3
        if (p == 2) {
            System.out.println("M" + p + " = 2^" + p + " - 1 = 3 es primo según Lucas-Lehmer");
            return;
        }

        // Calcular Mp = 2^p - 1
        System.out.println("Verificando M" + p + " = 2^" + p + " - 1");

        // Para p grandes, mostrar solo el proceso
        if (p > 50) {
            System.out.println("Aplicando Lucas-Lehmer para p=" + p + " (número muy grande)");
            determinarMersenneGrande(p);
            return;
        }

        long Mp = (1L << p) - 1; // 2^p - 1
        System.out.println("M" + p + " = " + Mp);

        // Aplicar algoritmo de Lucas-Lehmer
        if (aplicarLucasLehmer(p)) {
            System.out.println("M" + p + " es primo según Lucas-Lehmer");
        } else {
            System.out.println("M" + p + " no es primo según Lucas-Lehmer");
        }
    }

    /**
     * Aplica el algoritmo de Lucas-Lehmer
     * Algoritmo: S0 = 4, Si+1 = Si² - 2 (mod Mp)
     * Mp es primo ⟺ Sp-2 ≡ 0 (mod Mp)
     */
    private static boolean aplicarLucasLehmer(int p) {
        if (p == 2) return true;

        // Calcular Mp = 2^p - 1
        long Mp = (1L << p) - 1;

        // Inicializar S0 = 4
        long S = 4;

        System.out.println("Secuencia de Lucas-Lehmer:");
        System.out.println("S0 = " + S);

        // Iterar p-2 veces: Si+1 = Si² - 2 (mod Mp)
        for (int i = 1; i <= p - 2; i++) {
            S = ((S * S) - 2) % Mp;
            if (S < 0) S += Mp; // Asegurar resultado positivo

            System.out.println("S" + i + " = " + S);
        }

        // Mp es primo ⟺ Sp-2 ≡ 0 (mod Mp)
        System.out.println("Condición: S" + (p-2) + " ≡ 0 (mod M" + p + ") ?");
        System.out.println("Resultado: " + S + " ≡ 0 (mod " + Mp + ") = " + (S == 0));

        return S == 0;
    }

    /**
     * Versión para números de Mersenne grandes usando BigInteger
     */
    private static void determinarMersenneGrande(int p) {
        if (p > 200) {
            System.out.println("p demasiado grande para demostración práctica");
            return;
        }

        // Calcular Mp = 2^p - 1 usando BigInteger
        BigInteger Mp = BigInteger.valueOf(2).pow(p).subtract(BigInteger.ONE);

        System.out.println("M" + p + " tiene " + Mp.toString().length() + " dígitos");

        // Aplicar Lucas-Lehmer con BigInteger
        boolean resultado = aplicarLucasLehmerBigInteger(p, Mp);

        if (resultado) {
            System.out.println("M" + p + " es primo según Lucas-Lehmer (BigInteger)");
        } else {
            System.out.println("M" + p + " no es primo según Lucas-Lehmer (BigInteger)");
        }
    }

    /**
     * Lucas-Lehmer con BigInteger para números grandes
     */
    private static boolean aplicarLucasLehmerBigInteger(int p, BigInteger Mp) {
        if (p == 2) return true;

        BigInteger S = BigInteger.valueOf(4);
        BigInteger dos = BigInteger.valueOf(2);

        System.out.println("Ejecutando " + (p-2) + " iteraciones...");

        for (int i = 1; i <= p - 2; i++) {
            S = S.multiply(S).subtract(dos).mod(Mp);

            // Mostrar progreso para números grandes
            if (i % 10 == 0 || i <= 5 || i >= p - 7) {
                System.out.println("Iteración " + i + "/" + (p-2) + " completada");
            }
        }

        System.out.println("S" + (p-2) + " = 0? " + S.equals(BigInteger.ZERO));

        return S.equals(BigInteger.ZERO);
    }


    private static boolean esPrimo(int n) {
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