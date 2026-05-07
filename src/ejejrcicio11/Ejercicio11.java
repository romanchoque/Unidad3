package ejejrcicio11;

import java.util.Scanner;

public class Ejercicio11 {
	static Scanner entrada = new Scanner(System.in);
	static double saldo = 0;
	static int procedimiento;
	

	public static void main(String[] args) {
		menuinicial();
		while (true) {

			switch (procedimiento) {
			case 1:
				verSaldoActual();
				break;
			case 2:
				depositarDinero();
				break;
			case 3:
				retirarDinero();
				break;
			case 4:
				salir();
				return;
			default:
				System.out.println("Opcion invalida");

			}
			menuinicial();
		}

	}

	private static void verSaldoActual() {
		
		System.out.println("Su Saldo actual es:" + saldo);
	}

	public static void depositarDinero() {
		System.out.println("Ingrese la cantidad de dinero que desea depositar:");
		double dineroDepositado = entrada.nextDouble();

		if (dineroDepositado > 0) {
			saldo += dineroDepositado;
			System.out.println("Depósito realizado correctamente.");
		} else {
			System.out.println("Monto inválido intente denuevo:");
			dineroDepositado=entrada.nextDouble();
		}

	}

	public static void retirarDinero() {
		System.out.println("Ingrese la cantidad de dinero que desea retirar:");
		double dineroRetirado = entrada.nextDouble();
		if (saldo < dineroRetirado) {
			System.err.println("SALDO INSUFICIENTE");
			System.out.println("Intente un monto nuevamente:");
			dineroRetirado = entrada.nextDouble();}
		if(dineroRetirado <= saldo) {
			System.out.println("Dinero retirado EXITOSO su retiro fue de:"+dineroRetirado);
		}
		if ( dineroRetirado > 0) {
			saldo -= saldo-dineroRetirado;
				}

	}


	public static void salir() {
		System.out.println("Gracias por utilizar nuesto banco que tenga un buen dia :)");
		return;
	}

	public static void menuinicial() {

		System.out.println("----BIENVENIDO A BLUEBANK----");
		System.out.println("Seleccione el procedimiento que desea realizar:");
		System.out.println("Procedimiento 1:Ver saldo actual");
		System.out.println("Procedimiento 2:Depositar Dinero");
		System.out.println("Procedimiento 3:Retirar Dinero");
		System.out.println("Procedimiento 4:Salir");

		procedimiento = entrada.nextInt();

	}

}
