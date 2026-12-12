Proceso ej3
	Definir radio, area Como Real
	Escribir "Introduce el radio"
	Leer radio
	area <- areaCirculo(radio)
	Escribir "El área del círculo es ", area
FinProceso

SubProceso area <- areaCirculo(radio)
	Definir radio, area Como Real
	area <- PI * radio * radio
FinSubProceso
