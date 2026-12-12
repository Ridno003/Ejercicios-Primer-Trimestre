Proceso ej2
	Definir n, suma, media Como Real
	Definir contador Como Entero
	suma <- 0
	contador <- 0
	Repetir
		Escribir "Introduce un número (0 para terminar): "
		Leer n
		Si n <> 0 Entonces
			suma <- suma + n
			contador <- contador + 1
		FinSi
	Hasta Que n = 0
	Si contador > 0 Entonces
		media <- suma / contador
		Escribir "Suma: ", suma
		Escribir "Media: ", media
	Sino
		Escribir "No se ha introducido ningún número."
	FinSi
FinProceso
