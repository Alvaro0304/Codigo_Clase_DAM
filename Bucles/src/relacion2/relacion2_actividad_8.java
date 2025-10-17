package relacion2;

import java.util.Scanner;

public class relacion2_actividad_8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		//visualizar todos los años bisiestos entre 2000y2100 (divisibles entre 4 pero no entre 100 o 400)
		
		for (int anio= 2000; anio<=2100; anio++) {
			
			if ((anio%4 == 0 && anio%100 != 0)  || (anio % 400==0)) {
			System.out.println("El año"+anio+" es bisiesto.");
			
			}
		}
		sc.close();
	}

}
