Proceso ej10
	Definir n, i, divisores Como Entero
	Escribir "Introduce un número"
	Leer n
	divisores <- 0
	Para i <- 2 Hasta Trunc(Raiz(n)) Con Paso 1 Hacer
		Si n MOD i = 0 Entonces
			divisores <- divisores + 1
		FinSi
	FinPara
	Si n > 1 Y divisores = 0 Entonces
		Escribir "El número es primo"
	Sino
		Escribir "El número no es primo"
	FinSi
FinProceso
