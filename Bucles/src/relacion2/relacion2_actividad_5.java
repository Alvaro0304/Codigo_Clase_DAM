package relacion2;

import java.util.Scanner;

public class relacion2_actividad_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Introduce un numero para saber su tabla de multiplicar: ");
        
		//for (int rango=0; rango<=10;) {
       
        int num = sc.nextInt();
        	
        System.out.println("La tabla de multiplicar del número "+num+ " es: ");	
        System.out.println(+num+" x 1 = "+num*1);
        System.out.println(+num+" x 2 = "+num*2);
        System.out.println(+num+" x 3 = "+num*3);
        System.out.println(+num+" x 4 = "+num*4);
        System.out.println(+num+" x 5 = "+num*5);
        System.out.println(+num+" x 6 = "+num*6);
        System.out.println(+num+" x 7 = "+num*7);
        System.out.println(+num+" x 8 = "+num*8);
        System.out.println(+num+" x 9 = "+num*9);
        System.out.println(+num+" x 10 = "+num*10);
        
        
        
		sc.close();
	
        }
	
}
