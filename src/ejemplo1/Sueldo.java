package ejemplo1;

import java.util.Scanner;

/*Programa Java que compruebe si el sueldo de una persona es superior a
3000€ y muestre un mensaje por pantalla indicando que debe abonar
impuestos.*/
public class Sueldo {

	public static void main(String[] args) {
	//ZONA DE DATOS --> DECLARACIÓN e INICIALIZACIÓN de CONSTANTES y VARIABLES
	//DATOS ENTRADA
	int sueldo = 0;
	Scanner teclado = new Scanner (System.in);
	
	//ZONA DE INSTRUCCIONES
	//Simulamos leer dato de entrada 
	sueldo = 3000;
	System.out.println("Por favor, introduce el sueldo: ");
	sueldo = teclado.nextInt();
	
	//Condición 
	if (sueldo >= 3000 ) {
		System.out.println("Debes pagar impuesto!");
		}
	
	teclado.close();
	System.out.println("Bye!!");
	}
}
