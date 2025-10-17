package relacion2;

import java.util.Scanner;

public class Ejercicio1_Examen1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Contadores para cada tipo de calificación
        int insuficiente = 0;
        int suficiente = 0;
        int bien = 0;
        int notable = 0;
        int sobresaliente = 0;

        // Bucle for para leer las 10 notas
        for (int i = 1; i <= 10; i++) {
            double nota;
            // Validación con while (asegurar que la nota esté entre 0 y 10)
            while (true) {
            	
                System.out.print("Introduce la nota del alumno " + i + " (0-10): ");
                nota = sc.nextDouble();
                
                
                if (nota >= 0 && nota <= 10) {
                    break; // Sale del while si la nota es válida
                } else {
                    System.out.println("Error: la nota debe estar entre 0 y 10. Intenta de nuevo.");
                }
            }

            // Determinar la calificación usando switch
            switch ((int) nota) {
                case 0, 1, 2, 3, 4 -> insuficiente++;
                case 5 -> suficiente++;
                case 6 -> bien++;
                case 7, 8 -> notable++;
                case 9, 10 -> sobresaliente++;
            }
        }

        // Mostrar resultados formateados
        System.out.println("\n📊 RESULTADOS FINALES 📊");
        System.out.printf("Insuficientes:   %d%n", insuficiente);
        System.out.printf("Suficientes:     %d%n", suficiente);
        System.out.printf("Bien:            %d%n", bien);
        System.out.printf("Notables:        %d%n", notable);
        System.out.printf("Sobresalientes:  %d%n", sobresaliente);

        sc.close();
    }
}
