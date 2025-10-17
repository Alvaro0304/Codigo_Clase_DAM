package relacion;

public class Ejercicio15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Calcula el area y el volumen de un cilindro
		
		double diametro= 15.5;
		double altura= 42.4;
		
		double area= 2*(3.1416)*(diametro+altura);
		double radio = (double)(diametro/2);
		double volumen= 3.1416 * (radio*radio) * altura;
		
		
		System.out.println("El area es: "+area+" y el volumen es: "+volumen);
		
	}
	
}
