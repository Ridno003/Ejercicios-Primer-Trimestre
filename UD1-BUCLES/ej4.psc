Proceso ej4
	Definir letra Como Caracter
	Escribir "Introduce un carácter (espacio para terminar)"
	Leer letra
	Mientras letra <> " " Hacer
		Si letra = "a" O letra = "e" O letra = "i" O letra = "o" O letra = "u" O letra = "A" O letra = "E" O letra = "I" O letra = "O" O letra = "U" Entonces
			Escribir "VOCAL"
		Sino
			Escribir "NO VOCAL"
		FinSi
		Escribir "Introduce un carácter (espacio para terminar)"
		Leer letra
	FinMientras
FinProceso
