package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		String frase=ingresarfrase();
		int vocales=contarvocales(frase);
		System.out.println("La cantidad de vocales es: " + vocales);

	}
		
		private static String ingresarfrase() {
			System.out.println("Ingrese una frase");
			String frase = entrada.nextLine().toLowerCase();
			return frase;
	}

		private static int contarvocales(String frase) {
			
			
			int cantidadCaracteres = frase.length() ;
			int sumaVocales = 0;
			
			for (int i = 0; i < cantidadCaracteres ; i++) {
				 
				if ( frase.charAt( i ) == 'a' || 
						frase.charAt( i ) == 'e' ||
						frase.charAt( i ) == 'i'||
						frase.charAt( i ) == 'o' ||
						frase.charAt( i ) == 'u') {
					sumaVocales++;
				}
				
			}
		return sumaVocales;
	}



		
		
		
	


}
