package pokeclash;
//la pantalla de inicio obvio 
import java.util.Scanner;
import java.io.*;

public class Main {
	

    static Scanner sc = new Scanner(System.in);

    // variables para los jugadores
    static String jugador1;
    static String jugador2;
    static Jugador datosJugador1;
    static Jugador datosJugador2;

    // variable para el turno actual
    static int turno = 1;

    // nombre del archivo para guardar la partida
    static final String ARCHIVO = "pokeclash_save.dat";

    

    
    //=============================CLASE MAIN=============================
    public static void main(String[] args) {

        int opcion = 0;
        do {
    //esto sale al iniciar el juego ok
            System.out.println("\n");
            System.out.println("  ==========================================");
            System.out.println("  ||                                      ||");
            System.out.println("  ||          P O K E C L A S H           ||");
            System.out.println("  ||                                      ||");
            System.out.println("  ||       >>> RETRO BATTLE GAME <<<      ||");
            System.out.println("  ||                                      ||");
            System.out.println("  ==========================================");
            System.out.println();
            System.out.println("             [1] NUEVA PARTIDA");
            System.out.println("             [2] CONTINUAR");
            System.out.println("             [3] SALIR");
            System.out.println();
            System.out.println("  ==========================================");

            System.out.print("  Selecciona una opcion: ");

            if (!sc.hasNextInt()) {
            	System.out.println("Pon un numero.");
            	sc.next();
            	continue;
            }
            
            opcion = sc.nextInt();
            sc.nextLine();
            

            switch (opcion) {

                case 1:
                    // Reinicia el progreso anterior
                    File archivo = new File(ARCHIVO);

                    if (archivo.exists()) {
                        archivo.delete();
                    }

                    turno = 1;

                    System.out.println("\n");
                    System.out.println("  ==========================================");
                    System.out.println("\t\t NUEVA PARTIDA");
                    System.out.println("  ==========================================");

                    // Registro de jugadores, osea se colocan su nickname
                    System.out.print("\n  Nickname del jugador 1: ");
                    jugador1 = sc.nextLine();

                    System.out.print("  Nickname del jugador 2: ");
                    jugador2 = sc.nextLine();

                    System.out.println("\n  ==========================================");
                    System.out.println("             JUGADORES REGISTRADOS");
                    System.out.println("  ==========================================");
                    System.out.println("       PLAYER 1: " + jugador1);
                    System.out.println("       PLAYER 2: " + jugador2);
                    System.out.println("  ==========================================");

                    datosJugador1 = new Jugador(jugador1, 5);
                    datosJugador2 = new Jugador(jugador2, 5);
                    menuJuego();

                    break;

                case 2:
                    System.out.println("\n  La carga de partidas aun no esta conectada.");

                    break;
   
                case 3:
                	System.out.println("       GRACIAS POR JUGAR POKECLASH!");
                	System.out.println("  ==========================================");
                	
                	break;
                default:

                    System.out.println("\n  Opcion no valida.");
            }


        } while (opcion != 3);

    }


    public static void menuJuego() {

        int opcion = 0;

        do {

            System.out.println("\n");
            System.out.println("  ==========================================");
            System.out.println("             P O K E C L A S H");
            System.out.println("  ==========================================");

            // Mostrar jugador del turno actual
            if (turno == 1) {
                System.out.println("          TURNO DE: " + jugador1);
            } else {
                System.out.println("          TURNO DE: " + jugador2);
            }

            System.out.println("  ------------------------------------------");
            System.out.println("  [1] Capturar Pokemon ---> Fin del turno");
            System.out.println("  [2] Ver Pokedex");
            System.out.println("  [3] Buscar Pokemon");
            System.out.println("  [4] Armar equipo");
            System.out.println("  [5] Duelo --------------> Fin del turno");
            System.out.println("  [6] Volver al inicio");
            System.out.println("  ==========================================");

            System.out.print("  Selecciona una opcion: ");

            if (!sc.hasNextInt()) {
                System.out.println("Pon un numero.");
                sc.next();
                continue;
            }
            opcion = sc.nextInt();
            sc.nextLine();

            Jugador jugadorActual = turno == 1 ? datosJugador1 : datosJugador2;
            Jugador oponente = turno == 2 ? datosJugador2 : datosJugador1;

            switch (opcion) {

                case 1:
                	new Captura(jugadorActual, sc).iniciar();
                    break;
                case 2:

                    verPokedex(jugadorActual);

                    break;


                case 3:

                    if (jugadorActual.getPokedex().criaturasAtrapadas.isEmpty()) {
                        System.out.println("No hay criaturas atrapadas.");
                        break;
                    }
                    System.out.print("Nombre o tipo: ");
                    String buscar = sc.nextLine().trim().toLowerCase();
                    boolean encontrada = false;

                    for (Criatura criatura : jugadorActual.getPokedex().criaturasAtrapadas) {
                        if (criatura.getNombre().toLowerCase().contains(buscar)
                                || criatura.getTipo().toLowerCase().contains(buscar)) {
                            System.out.println("- " + criatura.getNombre() + " | " + criatura.getTipo()
                                    + " | Nv: " + criatura.getNivel());
                            encontrada = true;
                        }
                    }
                    if (!encontrada) {
                        System.out.println("No se encontro nada.");
                    }

                    break;


                case 4:

                    menuEquipo(jugadorActual, sc);

                    break;


                case 5:

                	if (datosJugador1 == null || datosJugador2 == null) {
                        System.out.println("Primero inicia una partida nueva.");
                        
                    } else if (jugadorActual.getEquipo().isEmpty()) {
                        System.out.println(jugadorActual.getNickname() + " no tiene criaturas en su equipo.");
                        
                    } else if (oponente.getEquipo().isEmpty()) {
                        System.out.println(oponente.getNickname() + " no tiene criaturas en su equipo.");
                        
                    } else if (!tieneCriaturaViva(jugadorActual.getEquipo())) {
                        System.out.println(jugadorActual.getNickname() + " no tiene criaturas con vida.");
                        
                    } else if (!tieneCriaturaViva(oponente.getEquipo())) {
                        System.out.println(oponente.getNickname() + " no tiene criaturas con vida.");
                        
                    } else {
                        Combate combate = new Combate(datosJugador1, datosJugador2, sc);
                        combate.iniciar();
                    }

                case 6:

                    System.out.println("\n  Volviendo al inicio.");
                    break;


                default:

                    System.out.println("\n  Opcion no valida.");

            }

            if (opcion == 1 || opcion == 5) {
                cambiarTurno();
            }

        } while (opcion != 6);

    }
    
    // pa verificar si las criaturas en el equipo tienen vida
    private static boolean tieneCriaturaViva(Equipo equipo) {
    	for (int i = 0; i < equipo.getOcupados(); i++) {
    		Criatura criatura = equipo.obtenerCriatura(i);
    		if (criatura != null && criatura.getPtsVida() > 0) {
    			return true;
    		}
    	}
    	return false;
    }

    // cambio de turno entre jugadores

    public static void cambiarTurno() {

        if (turno == 1) {
            turno = 2;

            System.out.println("\n");
            System.out.println("  ==========================================");
            System.out.println("              CAMBIO DE TURNO!");
            System.out.println("          AHORA JUEGA: " + jugador2);
            System.out.println("  ==========================================");

        } else {
            turno = 1;

            System.out.println("\n");
            System.out.println("  ==========================================");
            System.out.println("              CAMBIO DE TURNO!");
            System.out.println("          AHORA JUEGA: " + jugador1);
            System.out.println("  ==========================================");
        }

    }

	private static void verPokedex(Jugador jugador) {
		if (jugador.getPokedex().criaturasAtrapadas.isEmpty()) {
			System.out.println("  No tienes criaturas atrapadas.");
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

		if(eq.isEmpty()) {
			System.out.println("No tienes pokemones suficientes para armar un equipo.");
			return;
		}
		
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
				if (eq.isEmpty()) {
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
				if (eq.isEmpty()) {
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
				if (eq.isEmpty()) {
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
