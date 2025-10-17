Proceso sin_titulo
	
	Definir nota1,nota2,nota3,prom Como Real;
	Definir estado Como Caracter;
	
	Escribir "Ingrese la primera nota";
	Leer nota1;
	Escribir "Ingrese la segunda nota";
	Leer nota2;
	Escribir "Ingrese la tercera nota";
	Leer nota3;
	
	prom <- (nota1*0.25)+(nota2*0.30)+(nota3*0.45);
	
	Si prom>15 Entonces
		prom <- prom+1;
	FinSi
	
	Si prom>13 Entonces
		estado <- "Aprobado";
	SiNo 
		estado <- "Desaprobado";
	FinSi
	
	Escribir "El promedio es ", prom;
	Escribir "El alumno termino el año ",estado;
FinProceso
