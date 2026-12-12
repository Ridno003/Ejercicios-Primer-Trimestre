Proceso ej7
	Definir inf, sup, n, suma Como Real
	Definir fuera Como Entero
	Definir igualLimite Como Logico
	suma <- 0
	fuera <- 0
	igualLimite <- Falso
	Repetir
		Escribir "Introduce el límite inferior: "
		Leer inf
		Escribir "Introduce el límite superior: "
		Leer sup
		Si inf > sup Entonces
			Escribir "El límite inferior no puede ser mayor que el superior. Vuelve a introducirlos."
		FinSi
	Hasta Que inf <= sup
	Repetir
		Escribir "Introduce un número (0 para terminar): "
		Leer n
		Si n <> 0 Entonces
			Si n > inf Y n < sup Entonces
				suma <- suma + n
			Sino
				Si n = inf O n = sup Entonces
					igualLimite <- Verdadero
				Sino
					fuera <- fuera + 1
				FinSi
			FinSi
		FinSi
	Hasta Que n = 0
	Escribir "Suma de los números dentro del intervalo (abierto): ", suma
	Escribir "Números fuera del intervalo: ", fuera
	Si igualLimite Entonces
		Escribir "Sí se ha introducido algún número igual a un límite."
	Sino
		Escribir "No se ha introducido ningún número igual a un límite."
	FinSi
FinProceso
