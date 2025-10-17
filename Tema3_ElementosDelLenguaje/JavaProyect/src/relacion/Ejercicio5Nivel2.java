package relacion;

public class Ejercicio5Nivel2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Grados Fahrenheit a Celsius y viceversa
		
		//Declaracion de variables
		
		int gradosF=86;
		int gradosC=33;
		double gradosCelsius;
		double gradosFahrenheit;
		
		gradosCelsius= ((gradosF-32)/9)*5;
		gradosFahrenheit= ((gradosC*9)/5)+32;
		
		System.out.println(+gradosF+" grados Fahrenheit son "+gradosCelsius+" grados Celsius");
		System.out.println(+gradosC+" grados Celsius son "+gradosFahrenheit+" grados Fahrenheit");
	}

}
