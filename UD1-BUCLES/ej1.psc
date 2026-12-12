Proceso ej1
	Definir numero, intento, intentos Como Entero
	numero <- azar(100) + 1
	intentos <- 0
	Repetir
		Escribir "Introduce un número del 1 al 100"
		Leer intento
		intentos <- intentos + 1
		Si intento > numero Entonces
			Escribir "El número a adivinar es menor"
		Sino
			Si intento < numero Entonces
				Escribir "El número a adivinar es mayor"
			FinSi
		FinSi
		Si intento <> numero Entonces
			Escribir "Te quedan ", 10 - intentos, " intentos"
		FinSi
	Hasta Que intento = numero O intentos = 10
	Si intento = numero Entonces
		Escribir "Has acertado en ", intentos, " intentos"
	Sino
		Escribir "Has perdido, el número era ", numero
	FinSi
FinProceso
