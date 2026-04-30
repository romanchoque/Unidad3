package ejercicio10;

import java.util.Scanner;
public class Ejercicio10 {
	static Scanner entrada = new Scanner(System.in);
	public static void main(String[] args) {
		pedirDatos();
	}
	public static void pedirDatos( ) {
		System.out.println("Introdusca el nombre de la prenda:");
		String nombre=entrada.nextLine();
		nombre=validacionNombre(nombre);
		
		
		System.out.println("Introduca precio de la prenda:");
		double precio=entrada.nextDouble();
		precio=validacionPrecio(precio);
		imprimirDatos(nombre, precio);
	}
	
	private static String validacionNombre(String nombre) {
		while (nombre.isBlank()) {
           System.err.println("ERROR: El nombre no puede quedar vacío. Inténtelo de nuevo:");
           nombre = entrada.nextLine();
       }
		return nombre;       		
	}
public static double validacionPrecio(double precio) {
while (precio <0) {
	System.err.println("ERROR PRECIO INVALIDO no podes hacer una cosas bien ---Intentelo otra vez:I");
	precio=entrada.nextDouble();
	}
return precio;
	}
public static void imprimirDatos(String nombre, double precio) {
System.out.println("PRODUCTO:"+nombre);		
System.out.println("PRECIO:"+precio);		
}
}
	