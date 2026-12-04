package pokeclash;

import java.util.Random;
import java.util.Scanner;

public class Combate {

    private Jugador jugador1;
    private Jugador jugador2;
    private Scanner sc;
    private Random random;

    private int[] pocionesInstantaneas = {2, 2};
    private int[] caramelosExp = {2, 2};

    public Combate(Jugador jugador1, Jugador jugador2, Scanner sc) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.sc = sc;
        this.random = new Random();
    }

    public void iniciar() {
        Equipo eq1 = jugador1.getEquipo();
        Equipo eq2 = jugador2.getEquipo();

        if (eq1.estaVacio() || eq2.estaVacio()) {
            System.out.println("Ambos jugadores necesitan al menos una criatura en su equipo.");
            return;
        }

        int pos1 = buscarSiguienteViva(eq1, -1);
        int pos2 = buscarSiguienteViva(eq2, -1);
        if (pos1 == -1 || pos2 == -1) {
            System.out.println("No hay criaturas con vida disponible para combatir.");
            return;
        }

        Criatura actual1 = eq1.obtenerCriatura(pos1);
        Criatura actual2 = eq2.obtenerCriatura(pos2);
        int[] ataques1 = sortearTresAtaques(actual1);
        int[] ataques2 = sortearTresAtaques(actual2);

        System.out.println("\n==========================================");
        System.out.println("          ¡COMIENZA EL COMBATE!");
        System.out.println("  " + jugador1.getNickname() + " vs " + jugador2.getNickname());
        System.out.println("==========================================");

        int turno = 1;
        Jugador ganadorRendicion = null;

        while (actual1 != null && actual2 != null && ganadorRendicion == null) {
            System.out.println("\n--- TURNO " + turno + " ---");
            mostrarEstado(jugador1, actual1, jugador2, actual2);

            int acc1 = pedirAccionPrincipal(jugador1, actual1);
            if (acc1 == 4) {
                ganadorRendicion = jugador2;
                System.out.println("\n  ¡" + jugador1.getNickname() + " se ha rendido!");
                break;
            }

            int acc2 = pedirAccionPrincipal(jugador2, actual2);
            if (acc2 == 4) {
                ganadorRendicion = jugador1;
                System.out.println("\n  ¡" + jugador2.getNickname() + " se ha rendido!");
                break;
            }

            int mov1 = -1;
            int mov2 = -1;

            if (acc1 == 2) {
                Criatura n1 = cambiarPokemonCombate(jugador1, eq1, actual1);
                if (n1 != actual1) {
                    actual1 = n1;
                    ataques1 = sortearTresAtaques(actual1);
                }
            } else if (acc1 == 3) {
                actual1 = usarMochilaCombate(0, jugador1, actual1, eq1);
            } else if (acc1 == 1) {
                mov1 = pedirAtaque(jugador1, actual1, ataques1);
            }

            if (actual1 == null || actual2 == null) break;

            if (acc2 == 2) {
                Criatura n2 = cambiarPokemonCombate(jugador2, eq2, actual2);
                if (n2 != actual2) {
                    actual2 = n2;
                    ataques2 = sortearTresAtaques(actual2);
                }
            } else if (acc2 == 3) {
                actual2 = usarMochilaCombate(1, jugador2, actual2, eq2);
            } else if (acc2 == 1) {
                mov2 = pedirAtaque(jugador2, actual2, ataques2);
            }

            if (actual1 == null || actual2 == null) break;

            if (acc1 == 1 && acc2 == 1) {
                Criatura rivalAntes1 = actual2;
                Criatura rivalAntes2 = actual1;
                if (actual1.velocidad >= actual2.velocidad) {
                    actual2 = procesarTurnoGolpe(jugador1, actual1, mov1, jugador2, actual2, eq2);
                    if (actual2 != null && actual2 != rivalAntes1) ataques2 = sortearTresAtaques(actual2);
                    if (actual1 != null && actual2 != null) {
                        actual1 = procesarTurnoGolpe(jugador2, actual2, mov2, jugador1, actual1, eq1);
                        if (actual1 != null && actual1 != rivalAntes2) ataques1 = sortearTresAtaques(actual1);
                    }
                } else {
                    actual1 = procesarTurnoGolpe(jugador2, actual2, mov2, jugador1, actual1, eq1);
                    if (actual1 != null && actual1 != rivalAntes2) ataques1 = sortearTresAtaques(actual1);
                    if (actual1 != null && actual2 != null) {
                        actual2 = procesarTurnoGolpe(jugador1, actual1, mov1, jugador2, actual2, eq2);
                        if (actual2 != null && actual2 != rivalAntes1) ataques2 = sortearTresAtaques(actual2);
                    }
                }
            } else if (acc1 == 1) {
                Criatura rivalAntes = actual2;
                actual2 = procesarTurnoGolpe(jugador1, actual1, mov1, jugador2, actual2, eq2);
                if (actual2 != null && actual2 != rivalAntes) ataques2 = sortearTresAtaques(actual2);
            } else if (acc2 == 1) {
                Criatura rivalAntes = actual1;
                actual1 = procesarTurnoGolpe(jugador2, actual2, mov2, jugador1, actual1, eq1);
                if (actual1 != null && actual1 != rivalAntes) ataques1 = sortearTresAtaques(actual1);
            }

            turno++;
        }
        
        Jugador ganador = null;
        Jugador perdedor = null;

        if (ganadorRendicion != null) {
            ganador = ganadorRendicion;
            perdedor = (ganadorRendicion == jugador1) ? jugador2 : jugador1;
        } else if (actual1 != null && actual2 == null) {
            ganador = jugador1;
            perdedor = jugador2;
        } else if (actual2 != null && actual1 == null) {
            ganador = jugador2;
            perdedor = jugador1;
        }

        System.out.println("\n==========================================");
        System.out.println("            RESULTADO DEL COMBATE");
        System.out.println("==========================================");
        if (ganador != null && perdedor != null) {
            if (ganadorRendicion != null) {
                System.out.println("  ¡Ganador: " + ganador.getNickname() + " (por rendicion)!");
            } else {
                System.out.println("  ¡Ganador: " + ganador.getNickname() + "!");
            }
            otorgarRecompensas(ganador, perdedor);
        } else {
            System.out.println("  ¡Empate!");
        }
        System.out.println("==========================================");
    }

    private int[] sortearTresAtaques(Criatura c) {
        int[] elegidos = new int[3];
        int total = 0;
        int max = c.cantidadAtaques();

        while (total < 3) {
            int idx = random.nextInt(max);
            boolean repetido = false;
            for (int i = 0; i < total; i++) {
                if (elegidos[i] == idx) {
                    repetido = true;
                    break;
                }
            }
            if (!repetido) {
                elegidos[total] = idx;
                total++;
            }
        }
        return elegidos;
    }

    private int pedirAccionPrincipal(Jugador jugador, Criatura actual) {
        while (true) {
            System.out.println("\nAccion para " + jugador.getNickname() + " (Frente: " + actual.getNombre() + "):");
            System.out.println("  [1] Atacar");
            System.out.println("  [2] Cambiar Pokemon");
            System.out.println("  [3] Mochila");
            System.out.println("  [4] Rendirse");
            System.out.print("  Elige una opcion (1-4): ");
            if (!sc.hasNextInt()) {
                System.out.println("  Pon un numero.");
                sc.next();
                continue;
            }
            int op = sc.nextInt();
            sc.nextLine();
            if (op >= 1 && op <= 4) return op;
            System.out.println("  Opcion no valida.");
        }
    }

    private int pedirAtaque(Jugador jugador, Criatura criatura, int[] ataques) {
        while (true) {
            System.out.println("\nAtaques de " + criatura.getNombre() + " (" + jugador.getNickname() + "):");
            for (int i = 0; i < ataques.length; i++) {
                int idx = ataques[i];
                System.out.println("  [" + (i + 1) + "] " + criatura.getNombreAtaque(idx)
                        + " (Tipo: " + criatura.getTipoAtaque(idx)
                        + " | Poder: " + criatura.getPoderAtaque(idx) + ")");
            }
            System.out.print("Elige un ataque (1-3): ");
            if (!sc.hasNextInt()) {
                System.out.println("Pon un numero.");
                sc.next();
                continue;
            }
            int op = sc.nextInt();
            sc.nextLine();
            if (op >= 1 && op <= 3) return ataques[op - 1];
            System.out.println("Opcion no valida.");
        }
    }

    private Criatura cambiarPokemonCombate(Jugador jugador, Equipo eq, Criatura actual) {
        int total = eq.getOcupados();
        int disponibles = 0;
        for (int i = 0; i < total; i++) {
            Criatura c = eq.obtenerCriatura(i);
            if (c != null && c != actual && c.getPtsVida() > 0) disponibles++;
        }
        if (disponibles == 0) {
            System.out.println("  No tienes otro Pokemon vivo para cambiar.");
            return actual;
        }
        while (true) {
            System.out.println("\n  --- Elegir Pokemon (" + jugador.getNickname() + ") ---");
            for (int i = 0; i < total; i++) {
                Criatura c = eq.obtenerCriatura(i);
                if (c != null) {
                    String marca = (c == actual) ? " [ACTUAL]" : (c.getPtsVida() <= 0 ? " [DEBILITADO]" : "");
                    System.out.println("  [" + (i + 1) + "] " + c.getNombre() + " | HP: " + c.getPtsVida() + marca);
                }
            }
            System.out.print("  Numero: ");
            if (!sc.hasNextInt()) {
                System.out.println("  Pon un numero.");
                sc.next();
                continue;
            }
            int idx = sc.nextInt() - 1;
            sc.nextLine();
            if (idx < 0 || idx >= total) {
                System.out.println("  Fuera de rango.");
                continue;
            }
            Criatura elegida = eq.obtenerCriatura(idx);
            if (elegida == null || elegida.getPtsVida() <= 0 || elegida == actual) {
                System.out.println("  No puedes elegir ese Pokemon.");
                continue;
            }
            System.out.println("  ¡" + jugador.getNickname() + " saca a " + elegida.getNombre() + "!");
            return elegida;
        }
    }

    private Criatura usarMochilaCombate(int idxJugador, Jugador jugador, Criatura actual, Equipo eq) {
        while (true) {
            System.out.println("\n  --- Mochila de " + jugador.getNickname() + " ---");
            System.out.println("  [1] Pocion Instantanea (+40 HP) [" + pocionesInstantaneas[idxJugador] + "]");
            System.out.println("  [2] Caramelo (+20 EXP) [" + caramelosExp[idxJugador] + "]");
            System.out.println("  [0] Cancelar");
            System.out.print("  Elige: ");
            if (!sc.hasNextInt()) {
                System.out.println("  Pon un numero.");
                sc.next();
                continue;
            }
            int op = sc.nextInt();
            sc.nextLine();
            if (op == 0) return actual;
            if (op == 1 && pocionesInstantaneas[idxJugador] > 0) {
                pocionesInstantaneas[idxJugador]--;
                actual.setPtsVida(actual.getPtsVida() + 40);
                System.out.println("  " + actual.getNombre() + " recupera 40 HP (HP: " + actual.getPtsVida() + ").");
                return actual;
            }
            if (op == 2 && caramelosExp[idxJugador] > 0) {
                caramelosExp[idxJugador]--;
                actual.setExp(actual.getExp() + 20);
                System.out.println("  " + actual.getNombre() + " gana +20 EXP (EXP: " + actual.getExp() + ").");
                invocarSubirNivel(actual);
                return actual;
            }
            System.out.println("  Opcion no valida o sin objetos.");
        }
    }

    private Criatura procesarTurnoGolpe(Jugador jugAtq, Criatura atq, int idxAtaque,
                                          Jugador jugDef, Criatura def, Equipo eqDef) {
        if (atq.getPtsVida() <= 0 || def.getPtsVida() <= 0) {
            return def.getPtsVida() <= 0 ? null : def;
        }

        System.out.println("\n[" + jugAtq.getNickname() + "]");
        atq.ejecutarAtaque(idxAtaque);

        String nombreMov = atq.getNombreAtaque(idxAtaque);
        if ("Dia Soleado".equalsIgnoreCase(nombreMov)) {
            atq.setPtsVida(atq.getPtsVida() + 15);
            System.out.println("  " + atq.getNombre() + " recupera 15 HP (HP: " + atq.getPtsVida() + ").");
            return def;
        }
        if ("Somnifero".equalsIgnoreCase(nombreMov)) {
            def.setPtsVida(Math.max(0, def.getPtsVida() - 12));
            System.out.println("  " + def.getNombre() + " recibe 12 de dano (HP: " + def.getPtsVida() + ").");
            return verificarDebilitado(atq, jugDef, def, eqDef);
        }

        double mult = calcularMultiplicador(atq.getTipoAtaque(idxAtaque), def.getTipo());
        int defValida = Math.max(1, def.defensa);
        double calculo = ((atq.getAtaque() + atq.getPoderAtaque(idxAtaque)) * 0.65 - defValida * 0.25) * mult;
        int danio = Math.max(1, (int) Math.round(calculo));

        def.setPtsVida(Math.max(0, def.getPtsVida() - danio));
        if (mult > 1.0) System.out.println("  ¡Es super efectivo! (x1.5)");
        else if (mult < 1.0) System.out.println("  No es muy efectivo... (x0.5)");
        System.out.println("  " + def.getNombre() + " recibe " + danio + " de dano (HP: " + def.getPtsVida() + ").");

        return verificarDebilitado(atq, jugDef, def, eqDef);
    }

    private Criatura verificarDebilitado(Criatura atq, Jugador jugDef, Criatura def, Equipo eqDef) {
        if (def.getPtsVida() > 0) return def;
        System.out.println("  ¡" + def.getNombre() + " de " + jugDef.getNickname() + " se debilito!");
        atq.setExp(atq.getExp() + 35);
        invocarSubirNivel(atq);
        return buscarSiguienteVivaCriatura(jugDef, eqDef, -1);
    }
    
    private void otorgarRecompensas(Jugador ganador, Jugador perdedor) {
        ganador.agregarPokebolas(5);
        ganador.setCaramelos(ganador.getCaramelos() + 5);
        ganador.setPociones(ganador.getPociones() + 1);

        perdedor.agregarPokebolas(2);
        perdedor.setCaramelos(perdedor.getCaramelos() + 1);
        perdedor.setPociones(perdedor.getPociones() + 4);

        System.out.println("\n  --- RECOMPENSAS ---");
        System.out.println("  " + ganador.getNickname() + " (Ganador): +5 Pokebolas, +5 Caramelos, +1 Pocion Instantanea");
        System.out.println("  " + perdedor.getNickname() + " (Perdedor): +2 Pokebolas, +1 Caramelo, +4 Pociones Instantaneas");
    }

    private void invocarSubirNivel(Criatura criatura) {
        if (criatura instanceof Ponita) ((Ponita) criatura).subirNivel();
        else if (criatura instanceof Larpras) ((Larpras) criatura).subirNivel();
        else if (criatura instanceof Leefeon) ((Leefeon) criatura).subirNivel();
        else if (criatura instanceof Pikaaaa) ((Pikaaaa) criatura).subirNivel();
    }

    private String normalizarTipo(String tipo) {
        if (tipo == null) return "";
        return tipo.trim().toLowerCase().replace("é", "e");
    }

    private double calcularMultiplicador(String tipoAtq, String tipoDef) {
        String a = normalizarTipo(tipoAtq);
        String d = normalizarTipo(tipoDef);
        if ("fuego".equals(a)) {
            if ("planta".equals(d)) return 1.5;
            if ("agua".equals(d) || "fuego".equals(d)) return 0.5;
        } else if ("agua".equals(a)) {
            if ("fuego".equals(d)) return 1.5;
            if ("planta".equals(d) || "agua".equals(d)) return 0.5;
        } else if ("planta".equals(a)) {
            if ("agua".equals(d)) return 1.5;
            if ("fuego".equals(d) || "planta".equals(d)) return 0.5;
        } else if ("electrico".equals(a)) {
            if ("agua".equals(d)) return 1.5;
            if ("planta".equals(d) || "electrico".equals(d)) return 0.5;
        }
        return 1.0;
    }

    private int buscarSiguienteViva(Equipo equipo, int ignorar) {
        for (int i = 0; i < equipo.getOcupados(); i++) {
            if (i == ignorar) continue;
            Criatura c = equipo.obtenerCriatura(i);
            if (c != null && c.getPtsVida() > 0) return i;
        }
        return -1;
    }

    private Criatura buscarSiguienteVivaCriatura(Jugador jugador, Equipo eq, int ignorar) {
        int idx = buscarSiguienteViva(eq, ignorar);
        if (idx == -1) return null;
        Criatura sig = eq.obtenerCriatura(idx);
        System.out.println("  " + jugador.getNickname() + " saca a " + sig.getNombre() + "!");
        return sig;
    }

    private void mostrarEstado(Jugador j1, Criatura c1, Jugador j2, Criatura c2) {
        System.out.println("  " + j1.getNickname() + " -> " + c1.getNombre()
                + " [" + c1.getTipo() + "] HP: " + c1.getPtsVida() + " | EXP: " + c1.getExp() + " | Vel: " + c1.velocidad);
        System.out.println("  " + j2.getNickname() + " -> " + c2.getNombre()
                + " [" + c2.getTipo() + "] HP: " + c2.getPtsVida() + " | EXP: " + c2.getExp() + " | Vel: " + c2.velocidad);
    }
    
    
}
