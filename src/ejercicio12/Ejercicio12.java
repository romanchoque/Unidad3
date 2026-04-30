package ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	static Scanner entrada = new Scanner(System.in);	  
	public static void main(String[] args) {
	        double resultado = soloFraccionario();
	        System.out.printf("La parte fraccionaria es: %.1f %n", resultado);
	    }
	    private static double soloFraccionario() {
	        System.out.println("----BIENVENIDO USUARIO----");
	        System.out.println("Por favor ingrese un numero decimal:");
	       
	        double decimalIngresado = entrada.nextDouble();
	        return decimalIngresado - (int) decimalIngresado;
	    }


	

}
