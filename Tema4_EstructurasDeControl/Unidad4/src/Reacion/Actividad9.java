package Reacion;

import java.util.Scanner;

public class Actividad9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s = new Scanner(System.in);
		

		
		System.out.print("Ingrese un número real para saber si es par o no ");
		int num = s.nextInt();
		
		int divisor =2;
		double resto= num%divisor;
		
		if (resto==0) {
				System.out.println("El número es par");
		}else if (resto!=0){
			
			System.out.println("El número no es par");
		}else {
			System.out.println("El número introducido es incorrecto");
		}
		
		s.close();
	}

}
