package relacion;

import java.util.Scanner;

public class Relacion4_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner s = new Scanner(System.in);
		
		
		System.out.print("Introduce tu edad");
		int edad =s.nextInt();
		System.out.print("Introduce tu DNI sin letra");
		int dni= s.nextInt();
		s.nextLine();
		System.out.print("Introduce la letra de su DNI");
		String letra =s.nextLine();
		
		int suma=edad+dni;
		
		System.out.println("Su DNI completo es "+dni+letra);
		System.out.println("La suma de su edad y los numeros de su de DNI es "+suma);
		
		s.close();
	}

}
