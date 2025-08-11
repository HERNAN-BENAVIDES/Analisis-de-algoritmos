package co.edu.uniquindio;

import java.util.Scanner;

public class BailliePSW {

    /**
     * Test de Baillie-PSW para verificar primalidad
     * Combina Miller-Rabin base 2 + test de Lucas fuerte
     * @param numero número a verificar
     */
    public static void determinarNumeroPrimo(int numero) {
        // Casos especiales
        if (numero <= 1) {
            System.out.println("No es primo");
            return;
        }
        if (numero <= 3) {
            System.out.println("Es primo");
            return;
        }
        if (numero % 2 == 0) {
            System.out.println("No es primo (es par)");
            return;
        }

        // Verificar si es cuadrado perfecto
        if (esCuadradoPerfecto(numero)) {
            System.out.println("No es primo (es cuadrado perfecto)");
            return;
        }

        // Paso 1: Test de Miller-Rabin con base 2
        if (!testMillerRabinBase2(numero)) {
            System.out.println("No es primo (falló Miller-Rabin base 2)");
            return;
        }

        // Paso 2: Test de Lucas fuerte
        if (!testLucasFuerte(numero)) {
            System.out.println("No es primo (falló test de Lucas fuerte)");
            return;
        }

        System.out.println("Es probablemente primo según Baillie-PSW");
    }

    /**
     * Test de Miller-Rabin con base 2
     */
    private static boolean testMillerRabinBase2(int n) {
        // Escribir n-1 como d * 2^r
        int d = n - 1;
        int r = 0;
        while (d % 2 == 0) {
            d /= 2;
            r++;
        }

        // Calcular 2^d mod n
        long x = modularExponentiation(2, d, n);

        // Si 2^d ≡ 1 (mod n) o 2^d ≡ -1 (mod n)
        if (x == 1 || x == n - 1) {
            return true;
        }

        // Repetir r-1 veces
        for (int i = 0; i < r - 1; i++) {
            x = (x * x) % n;
            if (x == n - 1) {
                return true;
            }
        }

        return false;
    }

    /**
     * Test de Lucas fuerte
     */
    private static boolean testLucasFuerte(int n) {
        // Encontrar el primer D tal que el símbolo de Jacobi (D/n) = -1
        int D = encontrarD(n);
        if (D == 0) return false; // n es compuesto

        int P = 1;
        int Q = (1 - D) / 4;

        // Calcular n+1 = d * 2^s
        int delta = n + 1;
        int s = 0;
        while (delta % 2 == 0) {
            delta /= 2;
            s++;
        }
        int d = delta;

        // Calcular la secuencia de Lucas U_d y V_d
        long[] resultado = lucasUV(d, P, Q, n);
        long U = resultado[0];
        long V = resultado[1];

        // Si U_d ≡ 0 (mod n), entonces n pasa el test
        if (U == 0) {
            return true;
        }

        // Verificar si V_{d*2^r} ≡ 0 (mod n) para algún r = 0, 1, ..., s-1
        for (int r = 0; r < s; r++) {
            if (V == 0) {
                return true;
            }
            if (r < s - 1) {
                // V_{2k} = V_k^2 - 2*Q^k
                long Qr = modularExponentiation(Q, (d * (1L << r)) % (n - 1), n);
                if (Qr < 0) Qr += n;
                V = (V * V - 2 * Qr) % n;
                if (V < 0) V += n;
            }
        }

        return false;
    }

    /**
     * Encuentra el primer D en la secuencia 5, -7, 9, -11, 13, -15, ...
     * tal que el símbolo de Jacobi (D/n) = -1
     */
    private static int encontrarD(int n) {
        for (int i = 0; i < 20; i++) { // Límite de seguridad
            int D = (i % 2 == 0) ? (5 + 4 * i) : -(7 + 4 * i);
            int jacobi = simboloJacobi(Math.abs(D), n);
            if (D < 0) jacobi = -jacobi;

            if (jacobi == -1) {
                return D;
            } else if (jacobi == 0) {
                return 0; // n es compuesto
            }
        }
        return 5; // Valor por defecto
    }

    /**
     * Calcula U_k y V_k de la secuencia de Lucas usando el método binario
     */
    private static long[] lucasUV(int k, int P, int Q, int n) {
        long U = 1, V = P;
        long Qk = Q;

        if (k == 0) return new long[]{0, 2};
        if (k == 1) return new long[]{1, P};

        String bits = Integer.toBinaryString(k);

        for (int i = 1; i < bits.length(); i++) {
            // Doblar: U_{2m} = U_m * V_m, V_{2m} = V_m^2 - 2*Q^m
            long U2 = (U * V) % n;
            long V2 = (V * V - 2 * Qk) % n;
            if (V2 < 0) V2 += n;

            Qk = (Qk * Qk) % n;

            U = U2;
            V = V2;

            if (bits.charAt(i) == '1') {
                // Sumar 1: U_{m+1} = (P*U_m + V_m)/2, V_{m+1} = (D*U_m + P*V_m)/2
                long D = P * P - 4 * Q;
                long U1 = (P * U + V) % n;
                if (U1 % 2 == 1) U1 += n;
                U1 /= 2;

                long V1 = (D % n * U + P * V) % n;
                if (V1 < 0) V1 += n;
                if (V1 % 2 == 1) V1 += n;
                V1 /= 2;

                U = U1;
                V = V1;
                Qk = (Qk * Q) % n;
            }
        }

        return new long[]{U % n, V % n};
    }

    /**
     * Verifica si un número es cuadrado perfecto
     */
    private static boolean esCuadradoPerfecto(int n) {
        if (n < 0) return false;
        int raiz = (int) Math.sqrt(n);
        return raiz * raiz == n;
    }

    /**
     * Calcula el símbolo de Jacobi (a/n)
     */
    public static int simboloJacobi(int a, int n) {
        if (n <= 0 || n % 2 == 0) {
            return 0;
        }

        a = a % n;
        int resultado = 1;

        while (a != 0) {
            while (a % 2 == 0) {
                a /= 2;
                if (n % 8 == 3 || n % 8 == 5) {
                    resultado = -resultado;
                }
            }

            int temp = a;
            a = n;
            n = temp;

            if (a % 4 == 3 && n % 4 == 3) {
                resultado = -resultado;
            }

            a = a % n;
        }

        if (n == 1) {
            return resultado;
        } else {
            return 0;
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
}