package co.edu.uniquindio;

public class Main {

    public static void main(String[] args) {
        int numero = 19997;
        System.out.println("Verificando si el número " + numero + " es primo usando diferentes métodos:");
        //determinarNumeroPrimo(numero);
        //determinarNumeroPrimoFermat(numero);
        //determinarNumeroPrimoMillerRabin(numero);
        //determinarNumeroPrimoSolovayStrassen(numero);
        determinarNumeroPrimoBailliePSW(numero);
        determinarNumeroPrimoAKS(numero);
        //determinarNumeroPrimoWilson(numero);
        //  determinarNumeroPrimoLucasLehmer(numero);
        determinarNumeroPrimoLehmann(numero);
    }

    public static void determinarNumeroPrimo(int num) {
        int numero = num;

        long startTime = System.nanoTime();
        Primos.determinarNumeroPrimo1(numero);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (método 1): " + (endTime - startTime) + " nanosegundos \n");

        startTime = System.nanoTime();
        Primos.determinarNumeroPrimo2(numero);
        endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (método 2): " + (endTime - startTime) + " nanosegundos \n");

        startTime = System.nanoTime();
        Primos.determinarNumeroPrimo3(numero);
        endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (método 3): " + (endTime - startTime) + " nanosegundos \n");

        startTime = System.nanoTime();
        Primos.determinarNumeroPrimo4(numero);
        endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (método 4): " + (endTime - startTime) + " nanosegundos \n");

        startTime = System.nanoTime();
        Primos.determinarNumeroPrimo5(numero);
        endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (método 5): " + (endTime - startTime) + " nanosegundos \n");

    }

    public static void determinarNumeroPrimoFermat(int num) {
        int numero = num; // Número a verificar
        int k = 5; // Número de iteraciones

        long startTime = System.nanoTime();
        Fermat.determinarNumeroPrimoFermat(numero, k);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (Fermat): " + (endTime - startTime) + " nanosegundos \n");
    }

    public static void determinarNumeroPrimoMillerRabin(int num) {
        int numero = num; // Número a verificar
        int k = 5; // Número de iteraciones

        long startTime = System.nanoTime();
        MillerRabin.determinarNumeroPrimo(numero, k);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (Miller-Rabin): " + (endTime - startTime) + " nanosegundos \n");
    }

    public static void determinarNumeroPrimoSolovayStrassen(int num) {
        int numero = num; // Número a verificar
        int k = 5; // Número de iteraciones

        long startTime = System.nanoTime();
        SolovayStrassen.determinarNumeroPrimo(numero, k);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (Solovay-Strassen): " + (endTime - startTime) + " nanosegundos \n");
    }

    public static void determinarNumeroPrimoBailliePSW(int num) {
        int numero = num; // Número a verificar

        long startTime = System.nanoTime();
        BailliePSW.determinarNumeroPrimo(numero);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (Baillie-PSW): " + (endTime - startTime) + " nanosegundos \n");
    }

    public static void determinarNumeroPrimoAKS(int num) {
        int numero = num; // Número a verificar

        long startTime = System.nanoTime();
        AKS.determinarNumeroPrimoAKS(numero);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (AKS): " + (endTime - startTime) + " nanosegundos \n");
    }

    public static void determinarNumeroPrimoWilson(int num) {
        int numero = num; // Número a verificar

        long startTime = System.nanoTime();
        Wilson.determinarNumeroPrimoWilson(numero);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (Wilson): " + (endTime - startTime) + " nanosegundos \n");
    }

    public static void determinarNumeroPrimoLucasLehmer(int num) {
        int numero = num; // Número a verificar

        long startTime = System.nanoTime();
        LucasLehmer.determinarNumeroPrimoLucasLehmer(numero);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (Lucas-Lehmer): " + (endTime - startTime) + " nanosegundos \n");
    }

    public static void determinarNumeroPrimoLehmann(int num) {
        int numero = num; // Número a verificar
        int k = 5; // Número de iteraciones

        long startTime = System.nanoTime();
        Lehmann.determinarNumeroPrimoLehmann(numero, k);
        long endTime = System.nanoTime();
        System.out.println("Tiempo de ejecución (Lehmann): " + (endTime - startTime) + " nanosegundos \n");
    }
}