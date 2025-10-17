package relacion;

import java.util.Scanner;

public class Relacion3_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Sueldo_fijo, +5%Ventas, 1Euro/Km 60Euros/desplazamiento
		//-150 Euros	Sueldo-18%
		
		Scanner s = new Scanner(System.in);
		
		
		System.out.print("Introduce sueldo fijo");
		double sueldo= s.nextDouble();
		System.out.print("Introduce importes ventas");
		double ventas= s.nextDouble();
		System.out.print("Introduce kilómetros");
		double km= s.nextDouble();
		System.out.print("Días de desplazamiento");
		double dias= s.nextDouble();
		
		
		double irpf= sueldo*0.18;
		double retencion= sueldo-irpf;
		
		double comision= ventas-(ventas*0.05);
		double dietas= dias*60;
		double total= (km+retencion+dietas+comision)-150;
				
				
		System.out.printf("El sueldo total a precivir por el comercial es de "+(int)total+" euros");
		
		s.close();
	}

}
