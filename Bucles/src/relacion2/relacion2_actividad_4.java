package relacion2;

import java.util.Scanner;

public class relacion2_actividad_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
			int contraseña = 1234;
	        int intentos = 4;
	        boolean abierta = false;

	        while (intentos > 0) {
	            System.out.print("Introduce la contraseña de 4 dígitos: ");
	            int num = sc.nextInt();

	            if (num == contraseña) {
	                System.out.println("La caja fuerte se ha abierto satisfactoriamente");
	                abierta = true;
	                break;
	            } else {
	                intentos--;
	                if (intentos > 0) {
	                    System.out.println("Lo siento, esa no es la combinación. Le quedan " + intentos + " intentos.");
	                } else {
	                    System.out.println("La caja fuerte no se ha podido abrir");
	                }
	            }
	        }

	        sc.close();
	    }
	}