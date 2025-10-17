package Reacion;

import java.util.Scanner;

public class EjemploClaseEdad {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner c = new Scanner(System.in);
		
		System.out.print("Ingrese su edad: ");
		int edad = c.nextInt();
		
		String s= edad> 18? "Eres mayor de edad":"Eres menor de edad";
		System.out.println("Tienes"+edad+"años");
		System.out.println(s);
		
		c.close();
		
		
	}

}
