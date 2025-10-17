Proceso MediaAritmetica
	Definir num1 Como Real;
	Definir num2 Como Real;
	Definir resultado Como Real;
	
	Escribir "Inserte primer número" ;
	Leer num1 ;
	Escribir "Inserte segundo número" ;
	Leer num2 ;
	
	resultado = (num1 + num2) / 2;
	
	Si resultado < 0 Entonces
		Escribir "Los números introducidos no pueden ser negativos, inserte numeros positivos " ;
	SiNo
		Escribir "La media aritmética es: ", resultado ;
	FinSi
FinProceso