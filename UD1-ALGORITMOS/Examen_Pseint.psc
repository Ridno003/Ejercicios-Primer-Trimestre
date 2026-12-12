Subproceso Mostrarmenu
	Escribir "Menú de opciones"
	Escribir "*************************"
	Escribir "1.      Dibujar figura"
	Escribir "2.      Modificar String"
	Escribir "3.      Pedir credenciales"
	Escribir "4.      Salir"
	Escribir "*************************"
	Escribir "Opción: ", n, " >"
FinSubProceso

Subproceso Figura
	
	Escribir "Su figura "
	Leer n
	
	//El ejercicio nos pide que mostremos entre el 1 al 9 por eso hacemos si n es mayor a 1 o menor a 9
		Si n < 1 o n > 9 Entonces
		Escribir "Error"
	    SiNo
		Si n >= 1 y n <= 9 Entonces 
			para i <- 1 hasta n + 1 Hacer
				para k <- n hasta 1 con paso -1 Hacer
					escribir Sin Saltar k, " "
				FinPara
				para k <- 2 hasta n Hacer
					Escribir Sin Saltar k, " "
				FinPara
				Escribir ""
			FinPara
		FinSi
	FinSi
FinSubProceso

Subproceso ModificarString
	Escribir "Escriba su cadena"
	Leer cadena
    
	para i <- 1 hasta Longitud(cadena) Hacer
		//cadena i,i cogemos la del inicio hasta el final
		caracter <- Subcadena(cadena, i, i)
		segun caracter hacer
				"a", "A":
					nuevacadena <- Concatenar(nuevacadena, "4")
				"e", "E":
				    nuevacadena <- Concatenar(nuevacadena, "3")
			    "i", "I":
					nuevacadena <- Concatenar(nuevacadena, "2")
				"o", "O":	
					nuevacadena <- Concatenar(nuevacadena, "1")
				"u", "U":
					nuevacadena <- Concatenar(nuevacadena, "0")
				" ":
					nuevacadena <- Concatenar(nuevacadena, "_")			
		FinSegun
	FinPara
	Escribir "Resultado:",nuevacadena
FinSubProceso



SubProceso Pedircredenciales
	contador <- 0
		Repetir
			Escribir "Introduzca su nombre de usuario"
			Leer usuario
			Escribir "Introduzca la contraseña"
			Leer contraseña
			Si usuario = "pepe" y contraseña = "01234" Entonces
				contador <- contador + 4
				Escribir "Has entrado al sistema"
			Sino 
				Si usuario <> "pepe" y contraseña <> "01234" Entonces
				contador <- contador + 1
				Escribir "Nombre o usuario incorrecto. ha usado ", contador " intentos"
		    FinSi
		FinSi
		Hasta Que contador >= 3 
		Si contador = 3 Entonces
			Escribir "Cuenta bloqueada, hable con el administrador"
		Finsi
FinSubProceso
Algoritmo Programa
	//Programa muestre opciones en función de la opción elegida por usuario
	//procedimiento o Funcion 
	//numero no valido = error (volver a vmostrar menu)
	Repetir 
		Mostrarmenu
		Leer opt
		Si opt < 1 o opt > 4 Entonces
			Escribir "Error"
		FinSi
		Segun opt Hacer
					1:
						Figura
					2:
						ModificarString
					3:
						Pedircredenciales
					4:
						Escribir "salir"
				Fin Segun
			Hasta Que opt = 4; 
	       
FinAlgoritmo

 
	