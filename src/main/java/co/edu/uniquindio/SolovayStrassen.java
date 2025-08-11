package co.edu.uniquindio;


public class SolovayStrassen {

    /**
     * Algoritmo de Solovay-Strassen para verificar primalidad
     * @param numero número a verificar
     * @param k número de iteraciones (más iteraciones = mayor precisión)
     */
    public static void determinarNumeroPrimo(int numero, int k) {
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

        // Realizar k iteraciones del test
        for (int i = 0; i < k; i++) {
            // Generar número aleatorio a entre 2 y numero-1
            int a = 2 + (int)(Math.random() * (numero - 3));

            // Calcular el símbolo de Jacobi (a/numero)
            int jacobi = simboloJacobi(a, numero);

            // Si jacobi es 0, numero es compuesto
            if (jacobi == 0) {
                System.out.println("No es primo (símbolo de Jacobi es 0)");
                return;
            }

            // Calcular a^((numero-1)/2) mod numero
            int exponente = (numero - 1) / 2;
            int resultado = modularExponentiation(a, exponente, numero);

            // Normalizar jacobi para comparación
            int jacobiMod = jacobi % numero;
            if (jacobiMod < 0) jacobiMod += numero;

            // Si a^((numero-1)/2) ≢ (a/numero) (mod numero), entonces numero es compuesto
            if (resultado != jacobiMod) {
                System.out.println("No es primo (falló el test de Solovay-Strassen)");
                return;
            }
        }

        System.out.println("Es probablemente primo según Solovay-Strassen");
    }

    /**
     * Calcula el símbolo de Jacobi (a/n)
     */
    public static int simboloJacobi(int a, int n) {
        if (n <= 0 || n % 2 == 0) {
            throw new IllegalArgumentException("n debe ser un entero positivo impar");
        }

        a = a % n;
        int resultado = 1;

        while (a != 0) {
            // Eliminar factores de 2
            while (a % 2 == 0) {
                a /= 2;
                if (n % 8 == 3 || n % 8 == 5) {
                    resultado = -resultado;
                }
            }

            // Intercambiar a y n
            int temp = a;
            a = n;
            n = temp;

            // Aplicar reciprocidad cuadrática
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

}