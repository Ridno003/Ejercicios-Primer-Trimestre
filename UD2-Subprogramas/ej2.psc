Proceso ej2
	Definir base, resultado Como Real
	Definir exponente Como Entero
	Escribir "Introduce la base"
	Leer base
	Escribir "Introduce el exponente"
	Leer exponente
	resultado <- potencia(base, exponente)
	Escribir base, " elevado a ", exponente, " = ", resultado
FinProceso

SubProceso resultado <- potencia(base, exponente)
	Definir base, resultado Como Real
	Definir exponente, i Como Entero
	resultado <- 1
	Para i <- 1 Hasta exponente Con Paso 1 Hacer
		resultado <- resultado * base
	FinPara
FinSubProceso
