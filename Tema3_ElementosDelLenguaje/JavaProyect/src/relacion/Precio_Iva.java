package relacion;

import java.util.Scanner;

public class Precio_Iva{

	public static void main(String[] args) {
		// TODO Auto-generated method stub.
		//Pedir precio, iva que se le aplica, resultado y mostrarlo como entero.
		
		Scanner consola = new Scanner(System.in);
		
		double precio;
		double total;
		double iva= 1.21;
		
		System.out.print("\nIntroduzca importe ");
		precio = consola.nextDouble();
		total= precio*1.21;
		
		
		System.out.println("El incremento del iva será de un 21%.");
		System.out.println("Su importe total con iva incluido es de: "+(int)total);
		
		
		consola.close();
		
		
	}

}
