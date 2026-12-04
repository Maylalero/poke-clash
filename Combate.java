package pokeclash;

import java.util.Random;
import java.util.Scanner;

public class Combate {

    private Jugador jugador1;
    private Jugador jugador2;
    private Scanner sc;
    private Random random;


    private static final String[] NOMBRES_ATAQUES = {
        "Placaje", "Araniazo", "Mordisco",                              
        "Punio Fuego", "Lanzallamas", "Dia Soleado", "Ascuas",           
        "Hidro Bomba", "Burbuja", "Pistola Agua",                     
        "Drenaje", "Tormenta de Hojas", "Somnifero",                     
        "Trueno", "Impactrueno", "Alto Voltaje"                          
    };

    private static final String[] TIPOS_ATAQUES = {
        "Normal", "Normal", "Normal",
        "Fuego", "Fuego", "Fuego", "Fuego",
        "Agua", "Agua", "Agua",
        "Planta", "Planta", "Planta",
        "Electrico", "Electrico", "Electrico"
    };

    private static final int[] PODER_ATAQUES = {
        20, 22, 28,
        35, 45, 0, 25,
        42, 22, 28,
        28, 42, 0,
        45, 30, 38
    };

    private static final int[] ATAQUES_PONITA = {0, 1, 2, 3, 4, 5, 6};
    private static final int[] ATAQUES_LARPRAS = {0, 1, 2, 7, 8, 9};
    private static final int[] ATAQUES_LEEFEON = {0, 1, 2, 10, 11, 12};
    private static final int[] ATAQUES_PIKAAAA = {0, 1, 2, 13, 14, 15};
    private static final int[] ATAQUES_BASE = {0, 1, 2};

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

        int pos1 = buscarSiguienteViva(eq1);
        int pos2 = buscarSiguienteViva(eq2);

        if (pos1 == -1 || pos2 == -1) {
            System.out.println("No hay criaturas con vida disponible para combatir.");
            return;
        }

        Criatura actual1 = eq1.obtenerCriatura(pos1);
        Criatura actual2 = eq2.obtenerCriatura(pos2);


        int[] ataques1 = sortearTresAtaques(obtenerRepertorio(actual1));
        int[] ataques2 = sortearTresAtaques(obtenerRepertorio(actual2));

        System.out.println("\n==========================================");
        System.out.println("          ¡COMIENZA EL COMBATE!");
        System.out.println("  " + jugador1.getNickname() + " vs " + jugador2.getNickname());
        System.out.println("==========================================");

        int turno = 1;

        while (actual1 != null && actual2 != null) {
            System.out.println("\n--- TURNO " + turno + " ---");
            mostrarEstado(jugador1, actual1, jugador2, actual2);

            int elegido1 = pedirAtaque(jugador1, actual1, ataques1);
            int elegido2 = pedirAtaque(jugador2, actual2, ataques2);

 
            if (actual1.velocidad >= actual2.velocidad) {
                actual2 = procesarTurnoGolpe(jugador1, actual1, elegido1, jugador2, actual2, eq2);
                if (actual1 != null && actual2 != null) {
                    actual1 = procesarTurnoGolpe(jugador2, actual2, elegido2, jugador1, actual1, eq1);
                }
            } else {
                actual1 = procesarTurnoGolpe(jugador2, actual2, elegido2, jugador1, actual1, eq1);
                if (actual1 != null && actual2 != null) {
                    actual2 = procesarTurnoGolpe(jugador1, actual1, elegido1, jugador2, actual2, eq2);
                }
            }


            if (actual1 != null && ataques1 == null) {
                ataques1 = sortearTresAtaques(obtenerRepertorio(actual1));
            }
            if (actual2 != null && ataques2 == null) {
                ataques2 = sortearTresAtaques(obtenerRepertorio(actual2));
            }

            turno++;
        }

        System.out.println("\n==========================================");
        System.out.println("            RESULTADO DEL COMBATE");
        System.out.println("==========================================");
        if (actual1 != null) {
            System.out.println("  ¡Ganador: " + jugador1.getNickname() + "!");
        } else if (actual2 != null) {
            System.out.println("  ¡Ganador: " + jugador2.getNickname() + "!");
        } else {
            System.out.println("  ¡Empate!");
        }
        System.out.println("==========================================");
    }

    private int[] obtenerRepertorio(Criatura criatura) {
        if (criatura instanceof Ponita) return ATAQUES_PONITA;
        if (criatura instanceof Larpras) return ATAQUES_LARPRAS;
        if (criatura instanceof Leefeon) return ATAQUES_LEEFEON;
        if (criatura instanceof Pikaaaa) return ATAQUES_PIKAAAA;
        return ATAQUES_BASE;
    }

  
    private int[] sortearTresAtaques(int[] repertorio) {
        int[] elegidos = new int[3];
        int total = 0;

        while (total < 3) {
            int posAleatoria = random.nextInt(repertorio.length);
            int idAtaque = repertorio[posAleatoria];
            boolean repetido = false;

            for (int i = 0; i < total; i++) {
                if (elegidos[i] == idAtaque) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {
                elegidos[total] = idAtaque;
                total++;
            }
        }

        return elegidos;
    }

    private int pedirAtaque(Jugador jugador, Criatura criatura, int[] ataques) {
        while (true) {
            System.out.println("\nTurno de " + jugador.getNickname() + " con " + criatura.getNombre() + ":");
            for (int i = 0; i < ataques.length; i++) {
                int id = ataques[i];
                System.out.println("  [" + (i + 1) + "] " + NOMBRES_ATAQUES[id]
                        + " (Tipo: " + TIPOS_ATAQUES[id]
                        + " | Poder: " + PODER_ATAQUES[id] + ")");
            }
            System.out.print("Elige un ataque (1-3): ");

            if (!sc.hasNextInt()) {
                System.out.println("Pon un numero.");
                sc.next();
                continue;
            }

            int op = sc.nextInt();
            sc.nextLine();

            if (op >= 1 && op <= 3) {
                return ataques[op - 1];
            }
            System.out.println("Opcion no valida.");
        }
    }

    private Criatura procesarTurnoGolpe(Jugador jugAtq, Criatura atq, int idAtaque,
                                          Jugador jugDef, Criatura def, Equipo eqDef) {
        if (atq.getPtsVida() <= 0 || def.getPtsVida() <= 0) {
            return def.getPtsVida() <= 0 ? null : def;
        }

        System.out.println("\n[" + jugAtq.getNickname() + "]");
        ejecutarMetodoCriatura(atq, idAtaque);

        String nombreMov = NOMBRES_ATAQUES[idAtaque];


        if ("Dia Soleado".equalsIgnoreCase(nombreMov)) {
            atq.setPtsVida(atq.getPtsVida() + 15);
            System.out.println("  " + atq.getNombre() + " recupera 15 HP (HP: " + atq.getPtsVida() + ").");
            return def;
        }

        if ("Somnifero".equalsIgnoreCase(nombreMov)) {
            int danoSuenio = 12;
            def.setPtsVida(Math.max(0, def.getPtsVida() - danoSuenio));
            System.out.println("  El polen adormece a " + def.getNombre() + " y causa "
                    + danoSuenio + " de dano (HP: " + def.getPtsVida() + ").");
            return verificarDebilitado(atq, jugDef, def, eqDef);
        }

        double mult = calcularMultiplicador(TIPOS_ATAQUES[idAtaque], def.getTipo());
        int defValida = Math.max(1, def.defensa);
        double calculo = ((atq.getAtaque() + PODER_ATAQUES[idAtaque]) * 0.65 - defValida * 0.25) * mult;
        int danio = Math.max(1, (int) Math.round(calculo));

        def.setPtsVida(Math.max(0, def.getPtsVida() - danio));

        if (mult > 1.0) {
            System.out.println("  ¡Es super efectivo!");
        } else if (mult < 1.0) {
            System.out.println("  No es muy efectivo...");
        }

        System.out.println("  " + def.getNombre() + " recibe " + danio + " de dano (HP: " + def.getPtsVida() + ").");

        return verificarDebilitado(atq, jugDef, def, eqDef);
    }

    private Criatura verificarDebilitado(Criatura atq, Jugador jugDef, Criatura def, Equipo eqDef) {
        if (def.getPtsVida() > 0) {
            return def;
        }

        System.out.println("  ¡" + def.getNombre() + " de " + jugDef.getNickname() + " se debilito!");
        atq.setExp(atq.getExp() + 35);
        invocarSubirNivel(atq);

        int sig = buscarSiguienteViva(eqDef);
        if (sig == -1) {
            return null;
        }

        Criatura reemplazo = eqDef.obtenerCriatura(sig);
        System.out.println("  " + jugDef.getNickname() + " saca a " + reemplazo.getNombre() + "!");
        return reemplazo;
    }

    private void ejecutarMetodoCriatura(Criatura criatura, int id) {
        if (id == 0) {
            criatura.atacarPlacaje();
            return;
        }
        if (id == 1) {
            criatura.araniazo();
            return;
        }
        if (id == 2) {
            criatura.atacarMordizco();
            return;
        }

        if (criatura instanceof Ponita) {
            Ponita p = (Ponita) criatura;
            switch (id) {
                case 3: p.atacarPunioFuego(); break;
                case 4: p.atacarLanzallamas(); break;
                case 5: p.atacarDiaSoleado(); break;
                case 6: p.atacarAscuas(); break;
            }
        } else if (criatura instanceof Larpras) {
            Larpras l = (Larpras) criatura;
            switch (id) {
                case 7: l.atacarHidroBomba(); break;
                case 8: l.atacarBurbuja(); break;
                case 9: l.atacarPistolaAgua(); break;
            }
        } else if (criatura instanceof Leefeon) {
            Leefeon lf = (Leefeon) criatura;
            switch (id) {
                case 10: lf.atacarDrenaje(); break;
                case 11: lf.atacarTormentaDeHojas(); break;
                case 12: lf.atacarSomnifero(); break;
            }
        } else if (criatura instanceof Pikaaaa) {
            Pikaaaa pk = (Pikaaaa) criatura;
            switch (id) {
                case 13: pk.atacarTrueno(); break;
                case 14: pk.atacarImpactrueno(); break;
                case 15: pk.atacarAltoVoltaje(); break;
            }
        }
    }

    private void invocarSubirNivel(Criatura criatura) {
        if (criatura instanceof Ponita) ((Ponita) criatura).subirNivel();
        else if (criatura instanceof Larpras) ((Larpras) criatura).subirNivel();
        else if (criatura instanceof Leefeon) ((Leefeon) criatura).subirNivel();
        else if (criatura instanceof Pikaaaa) ((Pikaaaa) criatura).subirNivel();
    }

    private double calcularMultiplicador(String tipoAtq, String tipoDef) {
        String a = tipoAtq == null ? "" : tipoAtq.toLowerCase();
        String d = tipoDef == null ? "" : tipoDef.toLowerCase();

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

    private int buscarSiguienteViva(Equipo equipo) {
        for (int i = 0; i < equipo.getOcupados(); i++) {
            Criatura criatura = equipo.obtenerCriatura(i);
            if (criatura != null && criatura.getPtsVida() > 0) {
                return i;
            }
        }
        return -1;
    }

    private void mostrarEstado(Jugador j1, Criatura criatura1, Jugador j2, Criatura criatura2) {
        System.out.println("  " + j1.getNickname() + " -> " + criatura1.getNombre()
                + " [" + criatura1.getTipo() + "] HP: " + criatura1.getPtsVida() + " | Vel: " + criatura1.velocidad);
        System.out.println("  " + j2.getNickname() + " -> " + criatura2.getNombre()
                + " [" + criatura2.getTipo() + "] HP: " + criatura2.getPtsVida() + " | Vel: " + criatura2.velocidad);
    }
}
