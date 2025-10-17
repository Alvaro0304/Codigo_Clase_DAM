package Reacion;

import java.util.Scanner;

public class Actividad6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s = new Scanner(System.in);
		
		
		System.out.print("Ingrese el primer valor para ecuación de primer grado ax+b=0: (a) ");
		double valor1 = s.nextInt();
		System.out.print("Ingrese el segundo valor (b): ");
		double valor2 = s.nextInt();
		
		if (valor1==0){
			System.out.println("Esta ecuación no tiene solución real");
		}else {
			System.out.println("El resultado de su ecuación es: x = "+(-valor2)/valor1);
		}
		s.close();
	}

}
