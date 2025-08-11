package co.edu.uniquindio;

import static co.edu.uniquindio.Fermat.modularExponentiation;

public class MillerRabin {

    public static void determinarNumeroPrimo(int numero, int k) {
        if (numero <= 1) {
            System.out.println("No es primo");
            return;
        }
        if (numero <= 3) {
            System.out.println("Es primo");
            return;
        }

        // Descomponer numero-1 en d * 2^r
        int r = 0;
        int d = numero - 1;
        while (d % 2 == 0) {
            d /= 2;
            r++;
        }

        // Realizar k iteraciones del test de Miller-Rabin
        for (int i = 0; i < k; i++) {
            int a = 2 + (int)(Math.random() * (numero - 4));
            if (!millerRabinTest(a, d, r, numero)) {
                System.out.println("No es primo (falló el test de Miller-Rabin)");
                return;
            }
        }

        System.out.println("Es probablemente primo según Miller-Rabin");
    }

    private static boolean millerRabinTest(int a, int d, int r, int numero) {
        // Calcular x = a^d % numero
        int x = modularExponentiation(a, d, numero);
        if (x == 1 || x == numero - 1) {
            return true;
        }

        // Repetir r-1 veces
        for (int i = 0; i < r - 1; i++) {
            x = modularExponentiation(x, 2, numero);
            if (x == numero - 1) {
                return true;
            }
        }

        return false;
    }

}
