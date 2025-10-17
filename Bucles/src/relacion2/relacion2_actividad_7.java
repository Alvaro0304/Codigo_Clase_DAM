package relacion2;

import java.util.Scanner;

public class relacion2_actividad_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Introduce un número para mostrar el cuadrado y el cubo de dicho número y de los 5 siguientes números");
		int num =sc.nextInt();
		
		int num2=num+1;
		int num3=num2+1;
		int num4=num3+1;
		int num5=num4+1;
		
		
		
		System.out.println("Número      Cuadrado      Cubo");
		
		System.out.println(+num+"           "+(num*num)+"            "+(num*num*num));
		System.out.println(+num2+"           "+(num2*num2)+"            "+(num2*num2*num2));
		System.out.println(+num3+"           "+(num3*num3)+"            "+(num3*num3*num3));
		System.out.println(+num4+"           "+(num4*num4)+"            "+(num4*num4*num4));
		System.out.println(+num5+"           "+(num5*num5)+"            "+(num5*num5*num5));
		
		sc.close();
	}

}
