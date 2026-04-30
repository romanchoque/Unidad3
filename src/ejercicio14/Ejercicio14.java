package ejercicio14;

import java.util.Scanner;

public class Ejercicio14 {
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		double precioProductoIngresado = precioIngresado();
		double precioCalculado = precioTotal(precioProductoIngresado);
		System.out.println("El precio de su compra es de : "+ precioCalculado);
	}

	private static double precioIngresado() {
		System.out.println("----BIENVENIDO----");
		System.out.println("Por favor ingrese el precio de su producto:");
		double precioProducto=entrada.nextDouble();
	
		while (precioProducto <= 0) {
			System.err.println("PRECIO INCORRECTO");
			System.out.println("Intente un precio nuevamente:");
			precioProducto = entrada.nextDouble();}
		precioTotal(precioProducto);
		
		return precioProducto;
	}
	private static double precioTotal(double precioProducto) {
		
		 double porcentaje = 10;
		 double precioProductoFinal1 ;
		if (precioProducto >= 15000) {
			 precioProductoFinal1 =  precioProducto - (precioProducto * porcentaje)/100 ;
		} else {
			precioProductoFinal1 = precioProducto;
		}
		
		return precioProductoFinal1 ;
	}

}
