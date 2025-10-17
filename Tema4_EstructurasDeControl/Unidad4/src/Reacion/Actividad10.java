package Reacion;

import java.util.Scanner;

public class Actividad10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s = new Scanner(System.in);
		

		
		System.out.print("Ingrese la nota de su 1º examen de programación: ");
		double nota1 = s.nextInt();
		System.out.print("Ingrese la nota de su 2º examen de programación: ");
		double nota2 = s.nextInt();
		
		double media= (nota1+nota2)/2;
		String apto=null;
		
		if (media>=5) {
			System.out.println("Tu nota de programación es "+media);
		}else if (media<5) {
			System.out.println("¿Cuál a sido el resultado de su recuperción? (apto/no apto)");
			String recu= s.nextLine();
			s.nextLine();
			if (recu!=apto){
			System.out.println("Su nota es un "+media);
			}else {
				System.out.println("Su nota es un 5");
			}
			
			
		
		}
	}

}
