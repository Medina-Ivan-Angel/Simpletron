package main;

import java.util.Scanner;

import simpletron.Simpletron;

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
		
		while(input != endInput) {
			
			System.out.print(memoryPosition + " ? :");
			input = scanner.nextInt();
			simpletron.WriteMemoryPosition(memoryPosition, input);
			//TODO: VALIDAR INPUT
			
			memoryPosition++;
			
		}

		
		
		//EJECUTAR
		System.out.println("*** Se completó la carga del programa ***");
		System.out.println("*** Comienza la ejecución ***");
		
		simpletron.execute();
		simpletron.output();
	} 
	
	
	
	
	
	
	
}
