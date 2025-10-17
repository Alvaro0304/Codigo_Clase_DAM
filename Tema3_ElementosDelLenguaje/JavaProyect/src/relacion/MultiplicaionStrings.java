package relacion;

import java.util.Scanner;

public class MultiplicaionStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Recojo dos valores numericos pero los recojo como string, multiplicacion de los valores y mostrarlo.
		
		Scanner s = new Scanner(System.in);
		
		int resultado;
		
		System.out.print("Introduce valor1 ");
		String valor1= s.nextLine();
		System.out.print("Introduce valor2 ");
		String valor2= s.nextLine();
		int total1 = Integer.parseInt(valor1);
		int total2 = Integer.parseInt(valor2);
		resultado = total1*total2;
		
		System.out.println("El valor total es "+resultado);
		
		s.close();
	}

}
