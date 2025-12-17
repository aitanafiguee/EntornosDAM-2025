package ejemplowhile;
/*Programa Java que solicite la carga de un número entre 0 y 999, y nos muestre
 * un mensaje de cuántos dígitos tiene el mismo.
 * Finalizar el programa cuando se cargue el valor 0*/
import java.util.Scanner;

public class WhilePrueba {

	public static void main(String[] args) {
		//ZONA DE DATOS --> DECLARACIÓN e INICIALIZACIÓN de CONSTANTES y VARIABLES
		Scanner sc = new Scanner (System.in);
				//DATOS DE ENTRADA
				int numero = 0;
				//DATOS DE SALIDA
				//ZONA DE INSTRUCCIONES
				
				do {
					System.out.println(numero);
					}
				while (numero != 0); {
				//Simulamos leer el numero
				System.out.println("Por favor, ingrese un valor entre 0 y 999");
				numero = sc.nextInt();
				//Comprobamos con condiciones si tiene 1, 2 o 3 dígitos
				if (numero < 10) {
					System.out.println("El número tiene 1 dígito.");
				} else if (numero < 100) {
					System.out.println("El número tiene 2 dígitos"); 
				} else if (numero >= 100) {
					System.out.println("El número tiene 3 dígitos");
					}
			}
			sc.close();
			System.out.println("Bye!!");
	}

}
