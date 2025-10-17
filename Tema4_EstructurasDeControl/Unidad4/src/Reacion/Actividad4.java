package Reacion;

import java.util.Scanner;

public class Actividad4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner c = new Scanner(System.in);
		
		int sueldo = 12;
		
		System.out.print("Ingrese horas totales: ");
		int horas = c.nextInt();
		
		
		if ( horas==40){
			System.out.println("Su salario es de "+sueldo*40);
		}else if (horas>40) {
				System.out.println("Su salario extra es de "+((horas-40)*16)+" euros");	
		}else {
			System.out.println("Sus horas de trabajo no pueden ser menos que 40 horas semanales.");	
		}
		System.out.println("Su salario total será de "+horas*sueldo);
		
		
		c.close(); 
	}

}
