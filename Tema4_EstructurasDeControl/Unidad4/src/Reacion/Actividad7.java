package Reacion;

import java.util.Scanner;

public class Actividad7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s = new Scanner(System.in);
		

		
		System.out.print("Ingrese la nota de su 1º examen del 0 al 10: ");
		double nota1 = s.nextInt();
		System.out.print("Ingrese la nota de su 2º examen del 0 al 10: ");
		double nota2 = s.nextInt();
		System.out.print("Ingrese la nota de su 3º examen del 0 al 10: ");
		double nota3 = s.nextInt();
		
		double nota= (nota1+nota2+nota3)/3;
		
		
		if (nota>=0&&nota<5){
			System.out.println("Insuficiente");
		}else if (nota==5) {
			System.out.println("suficiente");		
		}else if (nota>5&&nota<7) {
			System.out.println("bien");
		}else if (nota>=7&&nota<9) {
			System.out.println("Notable");
		}else if (nota>=9&&nota<=10) {
			System.out.println("Sobresaliente");
		}else {
			System.out.println("Te has equivocado en alguna nota");	
		}
		
		s.close();
	}

}
