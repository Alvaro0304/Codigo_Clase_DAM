package relacion;

import java.util.Scanner;

public class Relacion4_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s = new Scanner(System.in);
		

		System.out.print("Introduce cantidad de pesetas");
		double pesetas =s.nextDouble();
		
		double euros =(pesetas*3)/500;
		
		System.out.println(pesetas+" euros son "+euros+" pesetas");
		
		s.close();
		
	}

}
