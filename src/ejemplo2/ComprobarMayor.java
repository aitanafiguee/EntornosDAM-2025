package ejemplo2;

import java.util.Scanner;

/*Programa Java que compruebe de dos números enteros distintos cual es el
mayor y lo muestre por pantalla.*/
public class ComprobarMayor {

	public static void main(String[] args) {
		//ZONA DE DATOS --> DECLARACIÓN e INICIALIZACIÓN de CONSTANTES y VARIABLES
		//DATOS DE ENTRADA
		int numero1 = 0, numero2 = 0;
		//DATOS DE SALIDA
		Scanner teclado = new Scanner(System.in);
		//ZONA DE INSTRUCCIONES
		//Simulamos leer datos de entrada
		numero1 = 80;
		numero2 = 20;
		numero1 = teclado.nextInt();
		numero2 = teclado.nextInt();
		
		//Condición
		if (numero1 > numero2 ) {
		System.out.println(numero1 + " es mayor que " + numero2);
			} else if (numero1 == numero2) {
				System.out.println(numero2 + " es igual " + numero1);
			} else if (numero1 < numero2 ) { 
				System.out.println(numero1 + " es menor que "+ numero2);
			} else {
				System.out.println("Algo raro pasa!!");
			}
		
		teclado.close();
		System.out.println("Bye!!!!");
		}
	}

