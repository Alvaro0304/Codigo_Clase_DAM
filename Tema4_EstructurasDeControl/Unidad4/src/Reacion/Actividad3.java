package Reacion;

import java.util.Scanner;

public class Actividad3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner c = new Scanner(System.in);
		
		System.out.print("Introduce un día de la semana (1-7): ");
		int dia = c.nextInt();
		
		
		switch(dia) {
			case 1: System.out.println("Lunes");
			break;
			case 2: System.out.println("Martes");
			break;
			case 3: System.out.println("Miércoles");
			break;
			case 4: System.out.println("Jueves");
			break;
			case 5: System.out.println("Viernes");
			break;
			case 6: System.out.println("Sábado");
			break;
			case 7: System.out.println("Domingo");
			break;
		default: System.out.println("Ese número no corresponde a ningún dia de la semana");
		
		}
		c.close();
		
	}

}
