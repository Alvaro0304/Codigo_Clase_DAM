package relacion;

import java.util.Scanner;

public class Relacion3_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s = new Scanner(System.in);
		
		
		System.out.print("Introduce precio inicial producto");
		double inicial= s.nextDouble();
		
		inicial*=1.30;
		double total=inicial;
		
		
		System.out.println("Para obtener un 30% de beneficio en el producto, este debe venderlo a "
				+total+" euros");

		s.close();
	}

}
