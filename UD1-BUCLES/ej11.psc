Proceso ej11
	Definir mes Como Entero
	Definir pago, total Como Real
	pago <- 10
	total <- 0
	Para mes <- 1 Hasta 20 Con Paso 1 Hacer
		Escribir "Mes ", mes, ": ", pago, " €"
		total <- total + pago
		pago <- pago * 2
	FinPara
	Escribir "Total pagado tras 20 meses: ", total, " €"
FinProceso
