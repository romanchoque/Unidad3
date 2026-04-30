package ejercicio15;

import java.util.Scanner;

public class Ejercicio15 {
	
	static Scanner entrada = new Scanner(System.in);
	public static void main(String[] args) {
		double notas = ingresoDeNotas();
		double promedio = promedioDeNotas(notas);
		String estado = estadoDeAlmuno(promedio);
		llamardatos(promedio,estado);
	}

	private static double ingresoDeNotas() {
		System.out.println("----BIENVENIDO ALUMNO/PROFESOR----");
		System.out.println("Ingresse las notas de 3 materias:");
		double notas = 0;
		 for (int i = 1; i <= 3; i++) {
			 System.out.print("Nota " + i + ": ");
	            notas += entrada.nextDouble();   
	            }
		 return notas;
	}
			private static double promedioDeNotas(double notas) {
				double promedio=notas/3;
				return promedio;
			}
			private static String estadoDeAlmuno(double promedio) {
				String estado="";
					if (promedio <=5) {
					estado = "DESAPROBADO"  ;}
					if(promedio >=6) {
						estado="APROBADO";
				} 
					
				
				return estado;
			}

			private static double llamardatos(double promedio,String estado) {
				System.out.println("Su promedio es:"+promedio);
				System.out.println("Y usted esta:"+estado);
				
				
				return 0;
				
			}

	
	
	
	
	
	
}
