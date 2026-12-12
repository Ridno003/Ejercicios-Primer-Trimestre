Proceso ej1
	Definir opcion Como Entero
	Repetir
		mostrarMenu
		Repetir
			Escribir "Elige una opción"
			Leer opcion
		Hasta Que opcion >= 1 Y opcion <= 4
		Segun opcion Hacer
			1:
				mostrarNumeros
			2:
				tablaDel8
			3:
				potenciasDe2
		FinSegun
	Hasta Que opcion = 4
FinProceso

SubProceso mostrarMenu
	Escribir ""
	Escribir "1. Mostrar los números del 1 al 10"
	Escribir "2. Mostrar la tabla de multiplicar del 8"
	Escribir "3. Mostrar las primeras diez potencias de 2"
	Escribir "4. Salir"
FinSubProceso

SubProceso mostrarNumeros
	Definir i Como Entero
	Para i <- 1 Hasta 10 Con Paso 1 Hacer
		Escribir i
	FinPara
FinSubProceso

SubProceso tablaDel8
	Definir i Como Entero
	Para i <- 1 Hasta 10 Con Paso 1 Hacer
		Escribir "8 x ", i, " = ", 8 * i
	FinPara
FinSubProceso

SubProceso potenciasDe2
	Definir i, potencia Como Entero
	potencia <- 1
	Para i <- 1 Hasta 10 Con Paso 1 Hacer
		potencia <- potencia * 2
		Escribir "2 elevado a ", i, " = ", potencia
	FinPara
FinSubProceso
