Proceso RadioEsfera
	Definir Radio Como Real;
	
	Escribir "Introduce el radio de una circunferencia" ;
	Leer Radio ;
	Si Radio <0 Entonces
		Mientras Radio < 0 Hacer 
			Escribir "Error, el radio debe ser mayor que cero" ;
		FinMientras
	SiNo
		Escribir " El area de la esfera de radio ", Radio " es: ", 4 * 3.141592 * Radio ** 2 ;
	FinSi
	
FinProceso
