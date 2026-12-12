Proceso ej4
	Definir cantidad, euros Como Real
	Definir moneda Como Entero
	Escribir "Introduce la cantidad"
	Leer cantidad
	Repetir
		Escribir "Moneda: 1. Dólares  2. Libras  3. Yenes"
		Leer moneda
	Hasta Que moneda >= 1 Y moneda <= 3
	euros <- ConversionMoneda(cantidad, moneda)
	Escribir cantidad, " equivalen a ", euros, " euros"
FinProceso

SubProceso euros <- ConversionMoneda(cantidad, moneda)
	Definir cantidad, euros Como Real
	Definir moneda Como Entero
	Si moneda = 1 Entonces
		euros <- cantidad * 0.95
	Sino
		Si moneda = 2 Entonces
			euros <- cantidad * 1.15
		Sino
			euros <- cantidad * 0.0062
		FinSi
	FinSi
FinSubProceso
