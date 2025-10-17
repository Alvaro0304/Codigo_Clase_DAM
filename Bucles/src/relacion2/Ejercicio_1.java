package Prueba;

import java.util.Scanner;

public class Ejercicio_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingresa las 10 notas de los alumnos(números enteros entre (0 y 10))");
		
		
		for (int rango=0; rango<=10; rango++) {
			int nota =sc.nextInt();
			
		
			while (nota>=0 && nota<=10); 
		
				if (nota>0 && nota<=4);{
				System.out.println("Insuficiente");
				break;
				
				}else if (nota>0 && nota<=4);
				System.out.println("Insuficiente");
				break;
				
				else if (nota==5);
				System.out.println("Suficiente");
				
				else if (nota==6);
				System.out.println("Bien");
				
				else if (nota>6 && nota<=8);
				System.out.println("Notable");
				
				else if (nota>8 && nota<=10);
				System.out.println("Sobresaliente");
				
				
				
			}
		

		
		sc.close();
	}

}
