Proceso ej3
	Definir cantidad, i, positivos, negativos, ceros Como Entero
	Definir n Como Real
	positivos <- 0
	negativos <- 0
	ceros <- 0
	Escribir "¿Cuántos números vas a introducir?"
	Leer cantidad
	Para i <- 1 Hasta cantidad Con Paso 1 Hacer
		Escribir "Número ", i, ": "
		Leer n
		Si n > 0 Entonces
			positivos <- positivos + 1
		Sino
			Si n < 0 Entonces
				negativos <- negativos + 1
			Sino
				ceros <- ceros + 1
			FinSi
		FinSi
	FinPara
	Escribir "Mayores que 0: ", positivos
	Escribir "Menores que 0: ", negativos
	Escribir "Iguales a 0: ", ceros
FinProceso
