package co.edu.uniquindio;

import java.math.BigInteger;
import java.util.Arrays;

/**
 * Implementación didáctica de AKS (prueba determinística de primalidad).
 * Esta versión realiza correctamente la verificación polinomial usando BigInteger
 * y reducción módulo (x^r - 1, n). No está optimizada para cifras muy grandes.
 */
public class AKS {

    public static void determinarNumeroPrimoAKS(int numero) {
        // Casos especiales
        if (numero <= 1) {
            System.out.println(numero + " -> No es primo");
            return;
        }
        if (numero <= 3) {
            System.out.println(numero + " -> Es primo");
            return;
        }

        if (esPotenciaPerfecta(numero)) {
            System.out.println(numero + " -> No es primo (es potencia perfecta)");
            return;
        }

        int r = encontrarR(numero);
        if (r == -1) {
            System.out.println(numero + " -> No es primo (error en encontrar r)");
            return;
        }

        // Paso 3: comprobar gcd con a <= r
        for (int a = 2; a <= r; a++) {
            int g = gcd(a, numero);
            if (g > 1 && g < numero) {
                System.out.println(numero + " -> No es primo (gcd(" + a + "," + numero + ")=" + g + ")");
                return;
            }
        }

        // Paso 4: si n <= r, usar fuerza bruta
        if (numero <= r) {
            if (esPrimoFuerzaBruta(numero)) System.out.println(numero + " -> Es primo");
            else System.out.println(numero + " -> No es primo (fuerza bruta)");
            return;
        }

        // Paso 5: verificación polinomial completa
        int limite = (int) Math.floor(Math.sqrt(phi(r)) * Math.log(numero));
        if (limite < 1) limite = 1;

        for (int a = 1; a <= limite; a++) {
            boolean ok = verificarCongruenciaPolinomial(a, numero, r);
            if (!ok) {
                System.out.println(numero + " -> No es primo (falló congruencia polinomial para a=" + a + ")");
                return;
            }
        }

        System.out.println(numero + " -> Es primo según AKS");
    }

    // ---------------------------------------------------------------------
    // Métodos auxiliares
    // ---------------------------------------------------------------------

    private static boolean esPotenciaPerfecta(int n) {
        if (n <= 1) return false;
        int maxExp = (int) (Math.log(n) / Math.log(2)) + 1;
        for (int b = 2; b <= maxExp; b++) {
            double a = Math.pow(n, 1.0 / b);
            int aInt = (int) Math.round(a);
            long potencia = 1L;
            for (int i = 0; i < b; i++) {
                potencia *= aInt;
                if (potencia > n) break;
            }
            if (potencia == n && aInt > 1) return true;
        }
        return false;
    }

    private static int encontrarR(int n) {
        double log2 = Math.log(n) / Math.log(2);
        int logSquared = (int) Math.ceil(log2 * log2);

        // límite práctico: teóricamente existe r <= (log n)^5
        int maxR = (int) Math.max(3, Math.ceil(Math.pow(log2, 5)));

        for (int r = 2; r <= maxR; r++) {
            if (gcd(n, r) == 1) {
                int orden = ordenMultiplicativo(n, r);
                if (orden > logSquared) return r;
            }
        }

        // si no se encuentra, devolvemos n (el algoritmo manejará esto en el paso 4)
        return n;
    }

    private static int ordenMultiplicativo(int n, int r) {
        if (gcd(n, r) != 1) return -1;
        int resultado = 1;
        int actual = n % r;
        while (actual != 1) {
            actual = (int) ((actual * 1L * (n % r)) % r);
            resultado++;
            if (resultado > r) return r; // guardia razonable
        }
        return resultado;
    }

    private static int phi(int n) {
        int resultado = n;
        int temp = n;
        for (int p = 2; p * p <= temp; p++) {
            if (temp % p == 0) {
                while (temp % p == 0) temp /= p;
                resultado -= resultado / p;
            }
        }
        if (temp > 1) resultado -= resultado / temp;
        return resultado;
    }

    // ---------------------------------------------------------------------
    // Verificación polinomial real usando BigInteger
    // Comprueba: (x + a)^n ≡ x^n + a (mod x^r - 1, n)
    // ---------------------------------------------------------------------
    private static boolean verificarCongruenciaPolinomial(int aInt, int nInt, int r) {
        BigInteger mod = BigInteger.valueOf(nInt);

        // Representación del polinomio base (x + a): coef[0] = a, coef[1] = 1
        BigInteger[] base = new BigInteger[r];
        Arrays.fill(base, BigInteger.ZERO);
        base[0] = BigInteger.valueOf(aInt).mod(mod);
        if (r > 1) base[1 % r] = BigInteger.ONE;

        BigInteger[] pow = polyPow(base, nInt, r, mod);

        // Objetivo: x^n + a reducido modulo x^r - 1
        BigInteger[] objetivo = new BigInteger[r];
        Arrays.fill(objetivo, BigInteger.ZERO);
        objetivo[nInt % r] = BigInteger.ONE; // coef de x^{n mod r}
        objetivo[0] = objetivo[0].add(BigInteger.valueOf(aInt)).mod(mod); // + a

        // comparar coeficientes
        for (int i = 0; i < r; i++) {
            BigInteger coef = pow[i].mod(mod);
            if (!coef.equals(objetivo[i])) return false;
        }
        return true;
    }

    private static BigInteger[] polyPow(BigInteger[] baseInit, int exp, int r, BigInteger mod) {
        BigInteger[] result = new BigInteger[r];
        Arrays.fill(result, BigInteger.ZERO);
        result[0] = BigInteger.ONE;

        BigInteger[] base = new BigInteger[r];
        System.arraycopy(baseInit, 0, base, 0, r);

        int e = exp;
        while (e > 0) {
            if ((e & 1) == 1) {
                result = polyMultiply(result, base, r, mod);
            }
            base = polyMultiply(base, base, r, mod);
            e >>= 1;
        }
        return result;
    }

    private static BigInteger[] polyMultiply(BigInteger[] A, BigInteger[] B, int r, BigInteger mod) {
        BigInteger[] C = new BigInteger[r];
        Arrays.fill(C, BigInteger.ZERO);

        for (int i = 0; i < r; i++) {
            if (A[i].equals(BigInteger.ZERO)) continue;
            for (int j = 0; j < r; j++) {
                if (B[j].equals(BigInteger.ZERO)) continue;
                int idx = (i + j) % r;
                C[idx] = C[idx].add(A[i].multiply(B[j]));
            }
            // Reducir periódicamente para mantener los BigInteger controlados
            for (int k = 0; k < r; k++) {
                C[k] = C[k].mod(mod);
            }
        }

        for (int k = 0; k < r; k++) C[k] = C[k].mod(mod);
        return C;
    }

    // ---------------------------------------------------------------------
    // Métodos auxiliares de primalidad y utilidades
    // ---------------------------------------------------------------------

    private static boolean esPrimoFuerzaBruta(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

}
