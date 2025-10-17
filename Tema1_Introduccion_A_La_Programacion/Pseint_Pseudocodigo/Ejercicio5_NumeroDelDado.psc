Proceso NumeroOpuestoDelDado
	Definir num Como Entero ;
	Escribir"Escribe el resultado del lanzamiento de un dado (Entre 1 y 6)" ;
	leer num ;
	Segun num Hacer
		1:
			Escribir "La cara opuesta es 6" ;
		2:
			Escribir "La cara opuesta es 5" ;
		3:
			Escribir "La cara opuesta es 4" ;
		4:
			Escribir "La cara opuesta es 3" ;
		5:
			Escribir "La cara opuesta es 2" ;
		6:
			Escribir "La cara opuesta es 1" ;
		De Otro Modo:
			Escribir "El numero introducido es incorrecto, introduzca un numero del 1 al 6" ;
	FinSegun
FinProceso
