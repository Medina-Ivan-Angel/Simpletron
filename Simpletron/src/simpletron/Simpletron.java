package simpletron;

import java.util.Scanner;

public class Simpletron {

	
	private int[] memory = new int[100];
	private int accumulator 	    = 0;  // Registro acumulador
	private int instructionCounter  = 0;  // Ubicacion de memoria que contiene la instruccion que se esta ejecutando
	private int operationCode       = 0;  // Operacion actual
	private int operand			    = 0;  // ubicacion de memoria en la que operará la instruccion actual
	private int instructionRegister = 0;  // Siguiente instruccion a ejecutar (de aca sale operand y operationCode)
	
	private Scanner scanner;
	
	// LMS
	//Operaciones de Entrada y Salida
	final int LEE 	 	  = 10;
	final int ESCRIBE 	  = 11;
	//Operaciones de carga / almacenamiento
	final int CARGA   	  = 20;
	final int ALMACENA 	  = 21;
	//Operaciones Aritmeticas
	final int SUMA 		  = 30;
	final int RESTA 	  = 31;
	final int DIVIDE 	  = 32;
	final int MULTIPLICA  = 33;
	//Operaciones de transferencia de control
	final int BIFURCA 	  = 40;
	final int BIFURCANEG  = 41;
	final int BIFURCACERO = 42;
	final int ALTO		  = 43;
	
	public Simpletron(Scanner scanner) {
		this.scanner = scanner;
	}
	
	public int ReadMemoryPosition(int index) {
		return memory[index];
	}
	
	public void WriteMemoryPosition(int index, int value) {
		memory[index] = value;
	}
	
	public void execute() {
		
		boolean is_exit = false;
		
		while(!is_exit) {
			
			//Buscamos el contenido de la siguiente instruccion a ejecutar
			instructionRegister = memory[instructionCounter];
			
			//Extraemos el operando y el codigo de operacion
			operationCode = instructionRegister / 100;
			operand		  = instructionRegister % 100;
			
			//Procesamos el codigo de operacion TODO: Pasar a POO
			switch(operationCode) {
			
				case LEE:
					System.out.println("Escriba un entero : ");
					int input = scanner.nextInt();
					memory[operand] = input;
					break;
				case ESCRIBE:
					System.out.println(">>> " + memory[operand]);
					break;
				case CARGA:
					accumulator = memory[operand];
					break;
				case ALMACENA:
					memory[operand] = accumulator;
					break;
				case SUMA:
					accumulator += memory[operand];
					break;
				case RESTA:
					accumulator -= memory[operand];
					break;
				case DIVIDE:
					accumulator /= memory[operand];
					break;
				case MULTIPLICA:
					accumulator *= memory[operand];
					break;
				case ALTO:
					System.out.println("*** Terminó la ejecución de Simpletron! ***");
					is_exit = true;
					break;
			}
			
			instructionCounter++;
		}
		
	}
	
	
	//Getters and Setters
	
	
	
}
