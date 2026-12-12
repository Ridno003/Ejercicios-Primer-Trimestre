Proceso ej5
	Definir a, b, i, aux Como Entero
	Escribir "Introduce el primer número: "
	Leer a
	Escribir "Introduce el segundo número: "
	Leer b
	Si a > b Entonces
		aux <- a
		a <- b
		b <- aux
	FinSi
	Escribir "Números pares entre ", a, " y ", b, ":"
	Para i <- a Hasta b Con Paso 1 Hacer
		Si i MOD 2 = 0 Entonces
			Escribir i
		FinSi
	FinPara
FinProceso
