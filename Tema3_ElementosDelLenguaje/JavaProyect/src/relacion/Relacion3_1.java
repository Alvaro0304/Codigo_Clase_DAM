package relacion;

import java.util.Scanner;

public class Relacion3_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		Scanner s = new Scanner(System.in);
	
		
		System.out.print("Introduce 1ªcalificacion ");
		double nota1= s.nextDouble();
		System.out.print("Introduce 2ªcalificacion ");
		double nota2= s.nextDouble();
		System.out.print("Introduce 3ªcalificacion ");
		double nota3= s.nextDouble();
		System.out.print("Introduce nota examen ");
		double notaExamen= s.nextDouble();
		System.out.print("Introduce nota trabajo ");
		double notaTrabajo= s.nextDouble();
		
		
		
		double parcial= (nota1+nota2+nota3)/3;
		double total= ((parcial*0.55)+ (notaExamen*0.30) + (notaTrabajo*0.15));
		
		
		
		System.out.println("Sus notas son, "+nota1+" "+nota2+" "+nota3);
		System.out.println("Su nota de examen es "+notaExamen);
		System.out.println("Su nota de trabajo final es "+notaTrabajo);
		System.out.printf("Su nota calificación total sería un %.2f",total);
		
		s.close();
	}

}
