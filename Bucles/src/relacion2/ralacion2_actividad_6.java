package relacion2;

import java.util.Scanner;

public class ralacion2_actividad_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc =new Scanner(System.in);
		
		System.out.println("Introduce numeros positivos para hacerles la media. "
				+"Introduzca un número negativo para dejar de introducir números.");
		int num= sc.nextInt();
		int contador= 0;
		int conteo= 0;
				
		while ( num >= 0) {
			contador++;
			conteo= conteo +num;
			num= sc.nextInt();
		}	
			
		if (contador > 0){
				
			double media= conteo/contador;
			System.out.println("La media correspondiente de dichos números son "+conteo+" entre "+contador+" números introducidos: "+media);
		} else {
			
			System.out.println("No se han introducido valores positivos");
			
		}
		
		sc.close();
		
	}

}
