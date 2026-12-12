Proceso ej5
	Definir a, b Como Entero
	a <- 5
	b <- 9
	Escribir "Antes: a = ", a, " y b = ", b
	intercambiar(a, b)
	Escribir "Después: a = ", a, " y b = ", b
FinProceso

SubProceso intercambiar(x Por Referencia, y Por Referencia)
	Definir x, y, auxiliar Como Entero
	auxiliar <- x
	x <- y
	y <- auxiliar
FinSubProceso
