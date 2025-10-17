package relacion2;

import java.util.Scanner;

public class Ejercicio2_Examen1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;
        int pares = 0;
        int impares = 0;
        int sumaTotal = 0;
        int sumaPares = 0;
        int sumaImpares = 0;

        // Bucle do...while para leer los 10 números
        do {
            System.out.print("Introduce el número " + (contador + 1) + ": ");
            int numero = sc.nextInt();

            // Suma total
            sumaTotal += numero;

            // Determinar si es par o impar usando if/else
            if (numero % 2 == 0) {
                pares++;
                sumaPares += numero;
            } else {
                impares++;
                sumaImpares += numero;
            }

            contador++;

        } while (contador < 10);  // Se repite hasta leer 10 números

        // Mostrar resultados
        System.out.println("\n📊 RESULTADOS 📊");
        System.out.println("----------------------------");
        System.out.println("Cantidad de números pares:   " + pares);
        System.out.println("Cantidad de números impares: " + impares);
        System.out.println("----------------------------");
        System.out.println("Suma total:                  " + sumaTotal);
        System.out.println("Suma de números pares:       " + sumaPares);
        System.out.println("Suma de números impares:     " + sumaImpares);
        System.out.println("----------------------------");

        sc.close();
    }
}