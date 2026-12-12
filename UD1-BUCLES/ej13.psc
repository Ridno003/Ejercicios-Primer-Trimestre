Proceso ej13
	Definir opcion Como Entero
	Definir a, b Como Real
	Repetir
		Escribir ""
		Escribir "===== MENÚ ====="
		Escribir "1. Saludar"
		Escribir "2. Sumar dos números"
		Escribir "3. Multiplicar dos números"
		Escribir "4. Salir"
		Escribir "Elige una opción: "
		Leer opcion
		Segun opcion Hacer
			1:
				Escribir "¡Hola!"
			2:
				Escribir "Primer número: "
				Leer a
				Escribir "Segundo número: "
				Leer b
				Escribir "Resultado: ", a + b
			3:
				Escribir "Primer número: "
				Leer a
				Escribir "Segundo número: "
				Leer b
				Escribir "Resultado: ", a * b
			4:
				Escribir "Saliendo..."
			De Otro Modo:
				Escribir "Opción no válida."
		FinSegun
	Hasta Que opcion = 4
FinProceso
