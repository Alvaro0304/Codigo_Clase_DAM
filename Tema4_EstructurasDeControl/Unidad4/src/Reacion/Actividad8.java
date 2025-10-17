package Reacion;

import java.util.Scanner;

public class Actividad8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s = new Scanner(System.in);
		

		
		System.out.print("Ingrase tres snúmero enteros para ordenarlos, ingrsa el primero: ");
		int num1 = s.nextInt();
		System.out.print("Ingresa el segundo: ");
		int num2 = s.nextInt();
		System.out.print("Ingresa el tercero: ");
		int num3 = s.nextInt();
		
		int menor, medio, mayor;
		
		if (num1<=num2&&num1<=num3){
			menor = num1;
			if(num2<=num3){
				medio = num2;
				mayor = num3;
			}else {
				medio= num3;
				mayor= num2;
			}
			
		}else if (num2<=num1&&num2<=num3){
			menor= num2;
			if (num1<=num3){
				medio= num1;
				mayor= num3;
			}else {
				medio= num3;
				mayor= num1;
			}
			
		} else {
	        menor= num3;
	        if (num1 <= num2) {
	            medio= num1;
	            mayor= num2;
	        } else {
	            medio= num2;
	            mayor= num1;
	        }
		}  
			
	        
	        System.out.println("Los números ordenados serían, "+menor+", "+medio+", "+mayor+".");
	        
	        s.close();
	   }

}
