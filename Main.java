package pokemonJODIDO;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Jugador jugador = new Jugador("Entrenador", 5);
		int opcion = 0;

		while (opcion != 6) {
			System.out.println("\n==============================");
			System.out.println("          MIERDAMON");
			System.out.println("==============================");
			System.out.println("1. Capturar pokemons");
			System.out.println("2. Ver pokedex");
			System.out.println("3. Buscar pokemons");
			System.out.println("4. Armar equipo");
			System.out.println("5. Duelo");
			System.out.println("6. Salir");
			System.out.print("Opcion: ");

			if (!sc.hasNextInt()) {
				System.out.println("Pon un numero.");
				sc.next();
				continue;
			}
			opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
				case 1:
					// Aqui va lo de captura
					System.out.println("Falta conectar captura.");
					break;

				case 2:
					verPokedex(jugador);
					break;

				case 3:
					if (jugador.getPokedex().criaturasAtrapadas.isEmpty()) {
						System.out.println("No hay criaturas atrapadas.");
						break;
					}
					System.out.print("Nombre o tipo: ");
					String buscar = sc.nextLine().trim().toLowerCase();
					boolean hay = false;

					for (int i = 0; i < jugador.getPokedex().criaturasAtrapadas.size(); i++) {
						Criatura c = jugador.getPokedex().criaturasAtrapadas.get(i);
						if (c.getNombre().toLowerCase().contains(buscar) || c.getTipo().toLowerCase().contains(buscar)) {
							System.out.println("- " + c.getNombre() + " | " + c.getTipo() + " | Nv: " + c.getNivel());
							hay = true;
						}
					}
					if (!hay) {
						System.out.println("No se encontro nada.");
					}
					break;

				case 4:
					menuEquipo(jugador, sc);
					break;

				case 5:
					if (jugador.getEquipo().estaVacio()) {
						System.out.println("No tienes criaturas en tu equipo.");
					} else {
						// Aqui va el duelo
						System.out.println("Falta conectar duelo (" + jugador.getEquipo().getOcupados() + "/3).");
					}
					break;

				case 6:
					System.out.println("Saliendo...");
					break;

				default:
					System.out.println("Opcion no valida.");
					break;
			}
		}

		sc.close();
	}

	private static void verPokedex(Jugador jugador) {
		if (jugador.getPokedex().criaturasAtrapadas.isEmpty()) {
			System.out.println("No tienes criaturas atrapadas.");
			return;
		}
		System.out.println("\n--- Pokedex ---");
		for (int i = 0; i < jugador.getPokedex().criaturasAtrapadas.size(); i++) {
			Criatura c = jugador.getPokedex().criaturasAtrapadas.get(i);
			System.out.println((i + 1) + ". " + c.getNombre() + " | Tipo: " + c.getTipo() + " | Nv: " + c.getNivel() + " | HP: " + c.getPtsVida() + " | ATQ: " + c.getAtaque());
		}
	}

	private static void menuEquipo(Jugador jugador, Scanner sc) {
		Equipo eq = jugador.getEquipo();
		int op = -1;

		while (op != 0) {
			System.out.println();
			eq.mostrar();
			System.out.println("\n1. Agregar al equipo");
			System.out.println("2. Cambiar integrante");
			System.out.println("3. Quitar integrante");
			System.out.println("4. Vaciar equipo");
			System.out.println("0. Regresar");
			System.out.print("Elige: ");

			if (!sc.hasNextInt()) {
				System.out.println("Pon un numero.");
				sc.next();
				continue;
			}
			op = sc.nextInt();
			sc.nextLine();

			if (op == 1) {
				if (jugador.getPokedex().criaturasAtrapadas.isEmpty()) {
					System.out.println("Primero atrapa criaturas.");
				} else if (eq.estaLleno()) {
					System.out.println("El equipo ya esta lleno.");
				} else {
					verPokedex(jugador);
					System.out.print("Numero de criatura: ");
					if (sc.hasNextInt()) {
						int pos = sc.nextInt() - 1;
						sc.nextLine();
						if (pos >= 0 && pos < jugador.getPokedex().criaturasAtrapadas.size()) {
							Criatura c = jugador.getPokedex().criaturasAtrapadas.get(pos);
							if (eq.agregar(c)) {
								System.out.println("Agregada.");
							} else {
								System.out.println("No se pudo agregar.");
							}
						} else {
							System.out.println("Numero fuera de rango.");
						}
					} else {
						System.out.println("Pon un numero.");
						sc.next();
					}
				}
			} else if (op == 2) {
				if (eq.estaVacio()) {
					System.out.println("El equipo esta vacio.");
				} else {
					eq.mostrar();
					System.out.print("Posicion a cambiar (1 a " + eq.getOcupados() + "): ");
					if (!sc.hasNextInt()) {
						System.out.println("Pon un numero.");
						sc.next();
						continue;
					}
					int posEquipo = sc.nextInt() - 1;
					sc.nextLine();

					verPokedex(jugador);
					System.out.print("Nueva criatura (numero): ");
					if (!sc.hasNextInt()) {
						System.out.println("Pon un numero.");
						sc.next();
						continue;
					}
					int posNueva = sc.nextInt() - 1;
					sc.nextLine();

					if (posNueva >= 0 && posNueva < jugador.getPokedex().criaturasAtrapadas.size()) {
						Criatura nueva = jugador.getPokedex().criaturasAtrapadas.get(posNueva);
						if (eq.cambiarIntegrante(posEquipo, nueva)) {
							System.out.println("Cambio hecho.");
						} else {
							System.out.println("No se pudo cambiar.");
						}
					} else {
						System.out.println("Numero fuera de rango.");
					}
				}
			} else if (op == 3) {
				if (eq.estaVacio()) {
					System.out.println("El equipo esta vacio.");
				} else {
					eq.mostrar();
					System.out.print("Posicion a quitar (1 a " + eq.getOcupados() + "): ");
					if (sc.hasNextInt()) {
						int pos = sc.nextInt() - 1;
						sc.nextLine();
						if (eq.quitarIntegrante(pos)) {
							System.out.println("Se quito del equipo.");
						} else {
							System.out.println("Posicion no valida.");
						}
					} else {
						System.out.println("Pon un numero.");
						sc.next();
					}
				}
			} else if (op == 4) {
				if (eq.estaVacio()) {
					System.out.println("Ya estaba vacio.");
				} else {
					eq.vaciarEquipo();
					System.out.println("Equipo vaciado.");
				}
			} else if (op != 0) {
				System.out.println("Opcion no valida.");
			}
		}
	}
}