package relacion2;

import java.util.Scanner;

public class relacion2_actividad_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner (System.in);
		
		System.out.println("introduce el tamaño de la base de la pirámide");
		int altura= sc.nextInt();
		sc.nextLine();
		
		System.out.println("introduce el carácter con el que rellenar la pirámide");
		String caracter= sc.nextLine();
		System.out.println();
		
		for (int i=1; i<=altura; i++) {
			
			for (int j=1; j<=(altura -i); j++) {
				System.out.print(" ");
			}
			for(int k=1; k<=(2*i-1);k++) {
				System.out.print(caracter);
			}
			System.out.println();
		}
		
		
		sc.close();
		
	}

}
