package relacion;

import java.util.Scanner;

public class LecturaConsolaDouble {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner consola = new Scanner(System.in);
		
		double cafe;
		double tostada;
		double total;
		
		System.out.print("\nPrecio del cafe: ");
		cafe = consola.nextDouble();//meter el precio con coma, por ejemplo 1,10
		System.out.print("\nPrecio de la tostada: ");
		tostada = consola.nextDouble();//meter el precio con coma, por ejemplo 1,10
		total= tostada + cafe;
		System.out.print("\nLa cuenta es "+total+ " euros");
		

		consola.close();
		
	}

}
