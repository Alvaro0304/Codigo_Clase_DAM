package relacion;

import java.util.Scanner;

public class Relacion4_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner consola = new Scanner(System.in);
		
		int numero1;
		int numero2;
		int numero3;
		double total;
		
		System.out.print("Ingrese el primer número: ");
		numero1 = consola.nextInt();
		System.out.print("Ingrse el segundo número: ");
		numero2 = consola.nextInt();
		System.out.print("Ingrse el tercer número: ");
		numero3 = consola.nextInt();

		total= (numero1 +numero2+numero3)/3;
		
		
		System.out.print("\nLa media aritmética de dichos números es:  "+total);
		

		consola.close();
		
	}

}
