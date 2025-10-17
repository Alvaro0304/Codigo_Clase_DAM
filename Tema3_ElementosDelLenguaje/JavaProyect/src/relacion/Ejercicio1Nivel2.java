package relacion;

import java.util.Scanner;

public class Ejercicio1Nivel2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Ejercicio 1y2 Relacion2
		
		Scanner s = new Scanner(System.in);
	
		
		System.out.print("Introduce valor1 ");
		double valor1= s.nextDouble();
		System.out.print("Introduce valor2 ");
		double valor2= s.nextDouble();
		System.out.print("Introduce valor3 ");
		double valor3= s.nextDouble();
		
		double resultado;
		resultado= (valor1+valor2+valor3)/3;
		
		System.out.printf("El resultado de la media de estos tres números es: "+resultado);
		
	}

}
