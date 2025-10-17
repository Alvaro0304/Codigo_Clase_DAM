Proceso Mayor_que
	Definir num1 Como Entero;
	Definir num2 Como Entero;
	
	Escribir " Introducir num1:" ;
	Leer num1;
	Escribir " Introducir num2: " ;
	Leer num2 ;
	
	Si num1 = num2 Entonces 
		Escribir "El numero 1 es igual que el numero2" ;
	SiNo 
		Si num1 < num2 Entonces
			Escribir"El numero1 es menor que el numero2" ;
		
		SiNo
			Escribir "El numero 2 es menor que el numero1" ;
		Fin Si	
	FinSi
FinProceso
