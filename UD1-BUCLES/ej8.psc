Proceso ej8
	Definir base, resultado Como Real
	Definir exponente, i Como Entero
	Escribir "Introduce la base (real): "
	Leer base
	Repetir
		Escribir "Introduce el exponente (entero positivo): "
		Leer exponente
	Hasta Que exponente >= 0
	resultado <- 1
	Para i <- 1 Hasta exponente Con Paso 1 Hacer
		resultado <- resultado * base
	FinPara
	Escribir base, " elevado a ", exponente, " = ", resultado
FinProceso
