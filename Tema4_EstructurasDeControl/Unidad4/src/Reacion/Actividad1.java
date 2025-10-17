package Reacion;

import java.util.Scanner;

public class Actividad1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Como convertir a minusculas:toLowerCase() 
		Scanner c = new Scanner(System.in);
		
		System.out.print("Introduce un día de la semana (1-5): ");
		int dia = c.nextInt();
		
		
		switch(dia) {
			case 1: System.out.println("El lunes a primera hora tienemos programación");
			break;
			case 2: System.out.println("El martes a primera hora tienemos programación");
			break;
			case 3: System.out.println("El miercoles a primera hora tienemos programación");
			break;
			case 4: System.out.println("El jueves a primera hora tienemos programación");
			break;
			case 5: System.out.println("El viernes a primera hora tienemos programación");
			break;
		
		default: System.out.println("Ese número no corresponde a ningún dia de la semana");
		
		}
		c.close();
	}

}
