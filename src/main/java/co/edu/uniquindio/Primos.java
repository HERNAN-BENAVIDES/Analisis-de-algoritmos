package co.edu.uniquindio;

public class Primos {

    public static void determinarNumeroPrimo1 (int numero)    {
        int resultado = 0;
        for(int i = 2; i < numero; i++ )        {
            if (numero % i == 0)            {
                resultado = 1;
            }
        }
        if (resultado == 0) {
            System.out.println("Es primo");
        } else {
            System.out.println("No es primo");
        }
    }

    public static void determinarNumeroPrimo2 (int numero) {

        int i;
        for (i=2; i <= numero / 2; i++) {
            if (numero % i == 0) {
                System.out.println("No es primo");
                return;
            }
        }
        System.out.println("Es primo");
    }

    public static void determinarNumeroPrimo3 (int numero) {
        int i;
        for (i = 2 ; i <= numero / 2 ; i++ ) {
            if ( numero % i == 0 ) {
                break;
            }
        }
        if ( numero / 2 < i ) {
            System.out.println("Es primo");
        }else{
            System.out.println("No es primo");
        }
    }

    public static void determinarNumeroPrimo4 (int numero) {
        for (int i = 2; i <= (int)Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                System.out.println("No es primo");
                return;
            }
        }
        System.out.println("Es primo");
    }

    public static void determinarNumeroPrimo5 (int numero) {
        if (numero < 2) {
            System.out.println("No es primo");
            return;
        }
        for (int i = 2; i * i <= numero; i++) {
            if (numero % i == 0) {
                System.out.println("No es primo");
                return;
            }
        }
        System.out.println("Es primo");
    }
}
