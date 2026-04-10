package ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {
	static Scanner entrada = new Scanner(System.in);

	static int opciones, puntajemaspro, puntajeingresado;

	public static void main(String[] args) {
		
		while (true) {
			
			menuinicial();
			
			switch (opciones) {
			case 1:
				ingresarPuntaje();
				break;
			case 2:
				mostrarmejorpuntaje();
				break;
			case 3:
				System.out.println("Adios Crack");
				return;
				
			}
		}

	}

	private static void validacionDeDatos() {
		while (puntajeingresado < 0 || puntajeingresado > 500)
			;
		System.out.println("PUNTAJE NO PERMITIDO!");
		int puntajeingresado = entrada.nextInt();

	}

	private static void menuinicial() {
		System.out.println("BIENVENIDO JUGADOR");
		System.out.println("Seleccione la opcion deseada");
		System.out.println("Opcion 1 :Registre puntaje de Chica Gamer");
		System.out.println("Opcion 2 :Mostrar el Puntaje mas Pro");
		System.out.println("Opcion 3 :SALIR WE");
		opciones = entrada.nextInt();

	}

	private static void ingresarPuntaje() {
		System.out.println("Ingrese su puntaje porfavor");
		puntajeingresado = entrada.nextInt();
		if (puntajeingresado > puntajemaspro) {
			puntajemaspro = puntajeingresado;
			
		}
	}

	private static void mostrarmejorpuntaje() {
		System.out.println("El puntaje mas Pro es:" + puntajemaspro);

	}
}
