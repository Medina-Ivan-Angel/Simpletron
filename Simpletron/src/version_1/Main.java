package version_1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		Simpletron simpletron = new Simpletron(scanner);
		int input = 0;
		int memoryPosition = 0;
		final int endInput = -9999;
				
		System.out.println("*** Bienvenido a Simpletron! ***");
		System.out.println("*** Por Favor, introduzca en su programa una instruccion ***");
		System.out.println("*** Teclee -9999 para dejar de introducir su programa");
		
		while (input != endInput) {

		    System.out.print(memoryPosition + " ? : ");

		    // Validamos. ¿Es un entero?
		    while (!scanner.hasNextInt()) {
		        System.out.println("Debe ingresar un número entero.");
		        scanner.next();
		        System.out.print(memoryPosition + " ? : ");
		    }

		    input = scanner.nextInt();

		    //¿Es el codigo de salida? 
		    if (input == endInput)
		        break;

		    //Esta el valor ingresado dentro del conjunto valido?
		    if (input < -9999 || input > 9999) {
		        System.out.println("El valor debe estar entre -9999 y 9999.");
		        continue;
		    }

		    simpletron.WriteMemoryPosition(memoryPosition, input);
		    memoryPosition++;
		}

		
		
		//EJECUTAR
		System.out.println("*** Se completó la carga del programa ***");
		System.out.println("*** Comienza la ejecución ***");
		
		simpletron.execute();
		simpletron.output();
	} 
	
	
	
	
	
	
	
}
