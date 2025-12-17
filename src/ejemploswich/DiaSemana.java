package ejemploswich;

import java.util.Scanner;

public class DiaSemana {
/* 
 * Programa Java que determine el día de la semana en función de un número del 1 al 7
 */
	public static void main(String[] args) {
		//ZONA DE DATOS --> DECLARACIÓN e INICIALIZACIÓN de CONSTANTES y VARIABLES
		Scanner sc = new Scanner (System.in);
		//DATOS DE ENTRADA
		int dia = 0;
		//DATOS DE SALIDA
		
		//ZONA DE INSTRUCCIONES
		//Simulamos leer el día
		System.out.println("Por favor, introduce el día: ");
		dia = sc.nextInt();
		
		//Determinamos en caso de distintos valores
		switch (dia) {
		case 1: 
			System.out.println("Lunes");
			break;
		case 2:
			System.out.println("Martes");
			break;
		case 3:
			System.out.println("Miércoles");
			break;
		case 4:
			System.out.println("Jueves");
			break;
		case 5:
			System.out.println("Viernes");
			break;
		case 6:
			System.out.println("Sábado");
			break;
		case 7:
			System.out.println("Domingo");
			break;
		default:
			System.out.println("Día invalido");
		}
		sc.close();
	System.out.println("Bye!!!!!");
	}

}
