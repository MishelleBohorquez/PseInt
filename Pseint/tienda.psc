Algoritmo tienda
	Escribir "Digite el valor total: "
	Leer cantidad
	Si cantidad > 500000 Entonces
		cantidad <- cantidad * 0.15
	SiNo
		Si cantidad >= 200000 y cantidad <= 500000 Entonces
			cantidad <- cantidad * 0.10
		Fin Si
	FinSi
	
	Escribir "Total a pagar: ", cantidad
FinAlgoritmo
