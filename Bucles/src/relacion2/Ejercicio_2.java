package Prueba;

import java.util.Scanner;

public class Ejercicio_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		int pares=0;
		int numpar=0;
		int impares=0;
		int numimpar=0;
		
		
		
		System.out.println("Ingresa 10 número esteros para saber cuales son pares e impares:");
		
		
		
		for ( int rango=0; rango<=10; rango++);{
			
			 int num =sc.nextInt();
			
			
				if (num%2==0) {
					pares+=num;
					numpar++;;
					
				}else if
					(num%2!=0)
					impares+=num;
					numimpar++;
				{	
				}
		}			
			
		int total=pares+impares;
				
		System.out.println("De los números introducidos, "+numpar+" numeros son pares, y "+numimpar+ " impares.");
		System.out.println("La suma total de todos los números introducidos es: "+total);
		System.out.println("La suma total de los números pares es: "+pares+". Y la suma de los impares: "+impares);
			
		sc.close();
		
	}

}
