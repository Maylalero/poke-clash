package monsterCollector;
//la pantalla de inicio obvio 
import java.util.Scanner;

public class Main {
	

    static Scanner sc = new Scanner(System.in);

    // variables para los jugadores
    static String jugador1;
    static String jugador2;
    static Jugador datosJugador1;
    static Jugador datosJugador2;

    // variable para el turno actual
    static int turno = 1;

    // para guardar la partida (eta mierda cambio mucho)
    static boolean partidaGuardada = false;
    static String respaldoJugador1;
    static String respaldoJugador2;
    static Jugador respaldoDatos1;
    static Jugador respaldoDatos2;
    static int respaldoTurno = 1;

    

    //==================================================================================================================
    //						=============================CLASE MAIN=============================
    //==================================================================================================================

    public static void main(String[] args) {

        int opcion = 0;
        do {
    //esto sale al iniciar el juego ok
            System.out.println("\n");
            System.out.println("  ==========================================");
            System.out.println("  ||                                      ||");
            System.out.println("  ||   M O N S T E R  C O L L E C T O R   ||");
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
                    System.out.println("       JUGADOR 1: " + jugador1);
                    System.out.println("       JUGADOR 2: " + jugador2);
                    System.out.println("  ==========================================");

                    datosJugador1 = new Jugador(jugador1, 10);
                    datosJugador2 = new Jugador(jugador2, 10);
                    menuJuego();

                    break;

                case 2:
                    if(cargarDesdeMemoria()) {
                    	System.out.println("  Continuando partida de " + jugador1 + " y " + jugador2 + ". . ." );
                    	menuJuego();
                    } else {
                    	System.out.println("  No hay una partida guardada.");
                    }
                    break;
   
                case 3:
                	System.out.println("       GRACIAS POR JUGAR MONSTER COLLECTOR!");
                	System.out.println("  ==========================================");
                	
                	break;
                default:

                    System.out.println("\n  Opcion no valida.");
            }


        } while (opcion != 3);

    }

    //==================================================================================================================
    //==================================================================================================================
    //==================================================================================================================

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
            System.out.println("  [1] Capturar criatura --> Esta opción acaba con tu turno.");
            System.out.println("  [2] Ver Enciclopedia de criaturas");
            System.out.println("  [3] Buscar criatura");
            System.out.println("  [4] Armar equipo");
            System.out.println("  [5] Duelo");
            System.out.println("  [6] Mochila");
            System.out.println("  [7] Volver al inicio");
            System.out.println("  ==========================================");

            System.out.print("  Selecciona una opcion: ");

            if (!sc.hasNextInt()) {
                System.out.println("Pon un numero.");
                sc.next();
                continue;
            }
            opcion = sc.nextInt();
            sc.nextLine();

            Jugador jugadorActual = (turno == 1 ? datosJugador1 : datosJugador2);
            Jugador oponente = (turno == 1 ? datosJugador1 : datosJugador2);

            switch (opcion) {

                case 1:
                	new Captura(jugadorActual, sc).iniciar();
                    break;
                case 2:

                    verEnciclopedia(jugadorActual);

                    break;


                case 3:

                    if (jugadorActual.getEnciclopedia().estaVacia()) {
                        System.out.println("  No hay criaturas atrapadas.");
                        break;
                    }
                    verEnciclopedia(jugadorActual);
                    
                    System.out.print("Criatura a buscar (puede ser por 'Nombre' o 'Tipo'): ");
                    String buscar = sc.nextLine().trim().toLowerCase();
                    boolean encontrada = false;

                    Criatura[] descubiertas = jugadorActual.getEnciclopedia().getCriaturasAtrapadas();
                    for (int i = 0; i < descubiertas.length; i++) {
                        Criatura criatura = descubiertas[i];
                        if (criatura != null
                                && (criatura.getNombre().toLowerCase().contains(buscar)
                                || criatura.getTipo().toLowerCase().contains(buscar))) {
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
                        
                    } else if (jugadorActual.getEquipo().estaVacio()) {
                        System.out.println("  " + jugadorActual.getNickname() + " no tiene criaturas en su equipo.");
                        
                    } else if (oponente.getEquipo().estaVacio()) {
                        System.out.println("  " + oponente.getNickname() + " no tiene criaturas en su equipo.");
                        
                    } else if (!tieneCriaturaViva(jugadorActual.getEquipo())) {
                        System.out.println("  " + jugadorActual.getNickname() + " no tiene criaturas con vida.");
                        
                    } else if (!tieneCriaturaViva(oponente.getEquipo())) {
                        System.out.println("  " + oponente.getNickname() + " no tiene criaturas con vida.");
                        
                    } else {
                        Combate combate = new Combate(datosJugador1, datosJugador2, sc);
                        combate.iniciar();
                    }
                	break;
                case 6:
                	abrirMochilaMenu(jugadorActual, sc);
                    break;

                case 7: 
                	System.out.println("\n  Volviendo al inicio.");
                	guardarEnMemoria();
                	break;

                default:

                    System.out.println("\n  Opcion no valida.");

            }

            if (opcion == 1 || opcion == 5) {
                cambiarTurno();
            }

        } while (opcion != 7);

    }

    private static void guardarEnMemoria() {
        if (datosJugador1 == null || datosJugador2 == null) {
            return;
        }
        respaldoJugador1 = jugador1;
        respaldoJugador2 = jugador2;
        respaldoDatos1 = datosJugador1;
        respaldoDatos2 = datosJugador2;
        respaldoTurno = turno;
        partidaGuardada = true;
    }
    
    private static boolean cargarDesdeMemoria() {
        if (!partidaGuardada || respaldoDatos1 == null || respaldoDatos2 == null) {
            return false;
        }
        jugador1 = respaldoJugador1;
        jugador2 = respaldoJugador2;
        datosJugador1 = respaldoDatos1;
        datosJugador2 = respaldoDatos2;
        turno = respaldoTurno;
        return true;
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

    private static void verEnciclopedia(Jugador jugador) {
		if (jugador.getEnciclopedia().estaVacia()) {
			System.out.println("  No tienes criaturas atrapadas.");
			return;
		}
		Criatura[] descubiertas = jugador.getEnciclopedia().getCriaturasAtrapadas();
		System.out.println("\n--- Pokedex ---");
		for (int i = 0; i < descubiertas.length; i++) {
			Criatura criatura = descubiertas[i];
			if (criatura != null) {
				String hpTexto = criatura.getMaxPtsVida() > 0
						? criatura.getPtsVida() + "/" + criatura.getMaxPtsVida()
						: String.valueOf(criatura.getPtsVida());
				System.out.println("  " + (i + 1) + ". " + criatura.getNombre() + " | Tipo: " + criatura.getTipo()
						+ " | Nv: " + criatura.getNivel() + " | HP: " + hpTexto + " | ATQ: " + criatura.getAtaque());
			}
		}
	}

	private static void abrirMochilaMenu(Jugador jugador, Scanner sc) {
        Equipo equipo = jugador.getEquipo();

        if (equipo.estaVacio()) {
            System.out.println("  No tienes criaturas en tu equipo para curar o subir el nivel.");
            return;
        }

        int op = -1;
        while (op != 0) {
            System.out.println("\n  --- MOCHILA DE " + jugador.getNickname() + " ---");
            System.out.println("  [1] Usar Pocion Instantanea (+40 HP) -> Tienes: " + jugador.getPociones());
            System.out.println("  [2] Usar Caramelo (+20 EXP) -> Tienes: " + jugador.getCaramelos());
            System.out.println("  [0] Regresar");
            System.out.print("  Elige una opcion: ");

            if (!sc.hasNextInt()) {
                System.out.println("  Pon un numero.");
                sc.next();
                continue;
            }
            op = sc.nextInt();
            sc.nextLine();

            if (op == 0) {
                return;
            }

            if (op == 1 && jugador.getPociones() <= 0) {
                System.out.println("  No te quedan Pociones Instantaneas.");
                continue;
            }
            
            
            if (op == 2 && jugador.getCaramelos() <= 0) {
                System.out.println("  No te quedan Caramelos.");
                continue;
            }
            if (op != 1 && op != 2) {
                System.out.println("  Opcion no valida.");
                continue;
            }
            
            System.out.println("\n  --- Elige una criatura de tu equipo ---");
            for (int i = 0; i < equipo.getOcupados(); i++) {
                Criatura c = equipo.obtenerCriatura(i);
                if (c != null) {
                    String hpTexto;
                    if (c.getMaxPtsVida() > 0) {
                        hpTexto = c.getPtsVida() + "/" + c.getMaxPtsVida();
                    } else {
                        hpTexto = "" + c.getPtsVida();
                    }
                    System.out.println("  [" + (i + 1) + "] " + c.getNombre()
                            + " | HP: " + hpTexto
                            + " | Nv: " + c.getNivel()
                            + " | EXP: " + c.getExp());
                }
            }
            System.out.print("  Numero de criatura: ");

            if (!sc.hasNextInt()) {
                System.out.println("  Pon un numero.");
                sc.next();
                continue;
            }
            int idx = sc.nextInt() - 1;
            sc.nextLine();

            if (idx < 0 || idx >= equipo.getOcupados()) {
                System.out.println("  Numero fuera de rango.");
                continue;
            }

            Criatura elegida = equipo.obtenerCriatura(idx);
            if (elegida == null) {
                System.out.println("  Criatura no valida.");
                continue;
            }

            if (op == 1) {
                int maxHp = elegida.getMaxPtsVida();
                int hpActual = elegida.getPtsVida();

                if (maxHp > 0 && hpActual >= maxHp) {
                    System.out.println("  " + elegida.getNombre() + " ya tiene la vida al maximo (" + hpActual + ").");
                    continue;
                }

                jugador.setPociones(jugador.getPociones() - 1);
                int nuevaVida = (maxHp > 0) ? Math.min(maxHp, hpActual + 40) : (hpActual + 40);
                elegida.setPtsVida(nuevaVida);
                System.out.println("  " + elegida.getNombre() + " recupero vida (HP: "
                        + elegida.getPtsVida() + (maxHp > 0 ? "/" + maxHp : "") + ").");
            } else {
                jugador.setCaramelos(jugador.getCaramelos() - 1);
                elegida.setExp(elegida.getExp() + 20);
                System.out.println("  " + elegida.getNombre() + " gano +20 EXP (EXP actual: " + elegida.getExp() + ").");
                invocarSubirNivelMenu(elegida);
            }
        }
    }

    private static void invocarSubirNivelMenu(Criatura criatura) {
        if (criatura instanceof Ponita) ((Ponita) criatura).subirNivel();
        else if (criatura instanceof Larpras) ((Larpras) criatura).subirNivel();
        else if (criatura instanceof Leefeon) ((Leefeon) criatura).subirNivel();
        else if (criatura instanceof Plika) ((Plika) criatura).subirNivel();
    }
	
	private static void menuEquipo(Jugador jugador, Scanner sc) {
		Equipo equipo = jugador.getEquipo();
		int opcion = -1;
		
		while (opcion != 0) {
			System.out.println();
            System.out.println("  ------------------------------------------");
			equipo.mostrar();
            System.out.println("  ------------------------------------------");
            
            if(jugador.getEnciclopedia().estaVacia()) {
            	System.out.println("  Captura primeramente una criatura.");
            	return;
            }
            
			System.out.println("  [1] Agregar al equipo");
			System.out.println("  [2]. Cambiar integrante");
			System.out.println("  [3]. Quitar integrante");
			System.out.println("  [4]. Vaciar equipo");
			System.out.println("  [0]. Regresar");
			System.out.print("  Elige: ");

			if (!sc.hasNextInt()) {
				System.out.println("  Pon un numero.");
				sc.next();
				continue;
			}
			opcion = sc.nextInt();
			sc.nextLine();

			if (opcion == 1) {
				if (equipo.estaLleno()) {
					System.out.println("  El equipo ya esta lleno.");
				} else {
					verEnciclopedia(jugador);
					Criatura[] descubiertas = jugador.getEnciclopedia().getCriaturasAtrapadas();
					System.out.print("  Numero de criatura: ");
					if (sc.hasNextInt()) {
						int pos = sc.nextInt() - 1;
						sc.nextLine();
						if (pos >= 0 && pos < jugador.getEnciclopedia().contarCriaturas()) {
							Criatura criatura = descubiertas[pos];
							
							if (equipo.agregar(criatura)) {
								System.out.println("  Agregada.");
							} else {
								System.out.println("  No se pudo agregar.");
							}
						} else {
							System.out.println("  Numero fuera de rango.");
						}
					} else {
						System.out.println("  Pon un numero.");
						sc.next();
					}
				}
			} else if (opcion == 2) {
				if (equipo.getOcupados() < 2) {
					System.out.println("  Necesitas al menos 2 criaturas en el equipo para cambiar posiciones.");
				} else {
					equipo.mostrar();
					System.out.print("  Posicion a cambiar (1 a " + equipo.getOcupados() + "): ");
					if (!sc.hasNextInt()) {
						System.out.println("  Pon un numero.");
						sc.next();
						continue;
					}
					int posicionA = sc.nextInt() - 1;
					sc.nextLine();

					System.out.print("  Segunda posicion a cambiar (1 a " + equipo.getOcupados() + "): ");
					if (!sc.hasNextInt()) {
						System.out.println("  Pon un numero.");
						sc.next();
						continue;
					}
					
					int posicionB = sc.nextInt() - 1;
					sc.nextLine();

					if (equipo.intercambiar(posicionA, posicionB)) {
						System.out.println("  Posiciones intercambiadas.");
					} else {
						System.out.println("  Posicion fuera de rango.");
					}
					
				}
			} else if (opcion == 3) {
				if (equipo.estaVacio()) {
					System.out.println("  El equipo esta vacio.");
				} else {
					equipo.mostrar();
					System.out.print("  Posicion a quitar (1 a " + equipo.getOcupados() + "): ");
					if (sc.hasNextInt()) {
						int pos = sc.nextInt() - 1;
						sc.nextLine();
						if (equipo.quitarIntegrante(pos)) {
							System.out.println("  Se quito del equipo.");
						} else {
							System.out.println("  Posicion no valida.");
						}
					} else {
						System.out.println("  Pon un numero.");
						sc.next();
					}
				}
			} else if (opcion == 4) {
				if (equipo.estaVacio()) {
					System.out.println("  Ya estaba vacio.");
				} else {
					equipo.vaciarEquipo();
					System.out.println("  Equipo vaciado.");
				}
			} else if (opcion != 0) {
				System.out.println("  Opcion no valida.");
			}
		}
	}
}