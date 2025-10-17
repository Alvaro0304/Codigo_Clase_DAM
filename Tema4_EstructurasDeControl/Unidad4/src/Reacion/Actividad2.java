package Reacion;

import java.util.Scanner;

public class Actividad2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s = new Scanner(System.in);
		

		
		System.out.print("Ingrese la hora(0-23): ");
		double hora = s.nextInt();
		
		if (hora>=6&&hora<=12){
			System.out.println("Buenos días");
			}else if (hora>=13&&hora<=20) {
			System.out.println("Buenas tardes");
			}else if (hora>=21&&hora<23) {
			System.out.println("Buenas noches");
			}else if (hora>=0&&hora<=5) {
			System.out.println("Buenas noches");
			}else {
			System.out.println("Hora introducida errónea");	
		}
		
		s.close();
		
	}

}
