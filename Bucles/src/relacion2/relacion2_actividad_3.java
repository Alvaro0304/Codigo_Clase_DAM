package relacion2;

import java.util.Scanner;

public class relacion2_actividad_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		int positivos=0;
		int negativos=0;
		
		System.out.println("Introduce 10 numeros enteros");
		
		for (int rango=0; rango<10; rango++) {
			int num = sc.nextInt();
			
			if (num > 0) {
                positivos++;
            } else {
                negativos++;
            }
			
		}
		
		 System.out.println("Cantidad de números positivos: " + positivos);
	     System.out.println("Cantidad de números negativos: " + negativos);

	        sc.close();
	}

}
