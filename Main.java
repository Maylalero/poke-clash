package pokemonJODIDO;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int opcion;
		
		System.out.println("==============================================");
		System.out.printf("%31s%n", "MIERDAMON");
		System.out.println("==============================================");
		System.out.println("1. Capturar pokemons");
		System.out.println("2. Ver pokedex");
		System.out.println("3. Buscar pokemons.");
		System.out.println("4. Armar equipo");
		System.out.println("5. Duelo.");
		System.out.println("5. salir");
		opcion = entrada.nextInt();
	}

}
