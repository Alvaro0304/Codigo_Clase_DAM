package relacion;

import java.util.Scanner;

public class Relacion3_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Total de personas en el grupo, cuantas mujeres y cuantos hombre
		
		Scanner s = new Scanner(System.in);
	
	
		System.out.print("Introduce numero de hombres ");
		int hombres= s.nextInt();
		System.out.print("Introduce numero de mujeres ");
		int mujeres= s.nextInt();
		
		int grupo= hombres+mujeres;
		
		double porcentajeHombre= (hombres*100)/grupo;
		double porcentajeMujer= (mujeres*100)/grupo;
		
		System.out.println("El porcentaje de hombres en la clase es del "+porcentajeHombre+"%");
		System.out.println("El porcentaje de mujeres en la clase es del "+porcentajeMujer+"%");
		
		s.close();
	}

}
