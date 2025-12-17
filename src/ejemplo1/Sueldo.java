package ejemplo1;
	/*Programa Java que compruebe si el sueldo de una persona es superior a
3000€ y muestre un mensaje por pantalla indicando que debe abonar
impuestos.*/
public class Sueldo {

	public static void main(String[] args) {
	//ZONA DE DATOS --> DECLARACIÓN e INICIALIZACIÓN de CONSTANTES y VARIABLES
	//DATOS ENTRADA
	int sueldo = 0;
	
	//ZONA DE INSTRUCCIONES
	//Simulamos leer dato de entrada 
	sueldo = 3000;
	
	//Condición 
	if (sueldo >= 3000 ) {
		System.out.println("Debes pagar impuesto!");
		}
		System.out.println("Bye!!");
	}
}
