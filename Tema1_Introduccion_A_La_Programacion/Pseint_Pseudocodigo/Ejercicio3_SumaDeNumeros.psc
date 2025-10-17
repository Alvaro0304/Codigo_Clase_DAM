Proceso SumaDeNumeros
	
	Definir num1 Como Real;
	Definir num2 Como Real;
	
	Escribir "Introduzca primer numero";
	Leer num1;
	
	Escribir "Introduce segundo numero";
	Leer num2;
	
	Si num1 + num2 > 0  Entonces
		Escribir "La suma es mayor que cero";
	SiNo
		Si num1 + num2 < 0 Entonces
			Escribir "La suma es menor que cero";
			
		SiNo 
			Escribir "La suma es igual a cero";
		FinSi
	FinSi
	
	
FinProceso
