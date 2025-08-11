package co.edu.uniquindio;

import java.util.Scanner;

public class Fermat {

    public static void determinarNumeroPrimoFermat(int numero, int k) {
        if (numero <= 1) {
            System.out.println("No es primo");
            return;
        }
        if (numero <= 3) {
            System.out.println("Es primo");
            return;
        }

        for (int i = 0; i < k; i++) {
            int a = 2 + (int)(Math.random() * (numero - 3));

            // Verificar si son coprimos
            // Si no son coprimos, entonces numero no es primo
            if (gcd(a, numero) != 1) {
                System.out.println("No es primo (gcd detectó un divisor)");
                return;
            }

            // Exponenciación modular segura
            if (modularExponentiation(a, numero - 1, numero) != 1) {
                System.out.println("No es primo (falló el test de Fermat)");
                return;
            }
        }

        System.out.println("Es probablemente primo según Fermat");
    }

    // Función para calcular a^b % mod eficientemente
    public static int modularExponentiation(int base, int exponent, int mod) {
        long result = 1;
        long a = base % mod;
        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = (result * a) % mod;
            }
            a = (a * a) % mod;
            exponent >>= 1;
        }
        return (int) result;
    }

    // Función para calcular el máximo común divisor
    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
