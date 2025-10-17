package relacion;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 100;
		int y = 999;
		int suma, resta, multiplicacion;
		double division;
		String frase ="La suma de las dos variables es :";
		
		
		System.out.println(x);
		System.out.println(y);
		System.out.println(x+y);
		
		//Operaciones 
		suma = x+y;
		resta = x-y;
		multiplicacion =x*y;
		division = (double)x/y;
		
		System.out.println(frase + suma);
		
		System.out.println("La operacion es: "+suma*3);
		System.out.println("La resta es: "+resta);
		System.out.println("La división es: "+division);
		System.out.println("La mujltiplicación es: "+multiplicacion);
	}

}
