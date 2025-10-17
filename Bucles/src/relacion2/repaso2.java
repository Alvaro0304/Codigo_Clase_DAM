package relacion2;

import java.util.Scanner;

public class repaso2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingrese la cantidad de números que constará la lista de valores para "
				+ "saber cuantos son positivos y cuantos negativos");
		int lista= sc.nextInt();
		
		int positivo=0;
		int negativo=0;
		
		System.out.println("Introduce los números de tu lista");
		
	
		for (int i=0; i<=lista; i++) {
			int num= sc.nextInt();
		
		
			if (num>0) {
				positivo++;
			}else if (num<0) {
				negativo++;
			}
		}	
			System.out.println("Cantidad de números positivos: "+positivo);				
			System.out.println("Cantidad de números negativos: "+negativo);
		
		sc.close();
	}

}
