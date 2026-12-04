package pokeclash;

import java.util.Scanner;

public class Captura {

    private final Jugador jugador;
    private final Scanner sc;

    public Captura(Jugador jugador, Scanner sc) {
        this.jugador = jugador;
        this.sc = sc;
    }

    public void iniciar() {
        if (jugador.getmochila().isEmpty()) {
            System.out.println("No te quedan bolas en la mochila.");
            return;
        }

        Criatura salvaje = generarCriaturaSalvaje();
        Ball bola = jugador.getmochila().get(0);
        int porcentaje = (int) Math.round(bola.chancePorcentaje(salvaje) * 100);

        System.out.println("\n==========================================");
        System.out.println("       ¡APARECIO UNA CRIATURA SALVAJE!");
        System.out.println("==========================================");
        System.out.println("  Nombre : " + salvaje.getNombre());
        System.out.println("  Tipo   : " + salvaje.getTipo());
        System.out.println("  Nivel  : " + salvaje.getNivel());
        System.out.println("  HP     : " + salvaje.getPtsVida());
        System.out.println("  Ataque : " + salvaje.getAtaque());
        System.out.println("  Bolas disponibles: " + jugador.getmochila().size() + " (Prob. aprox: " + porcentaje + "%)");
        System.out.println("  [1] Lanzar Ball");
        System.out.println("  [2] Huir");
        System.out.print("  Elige una opcion: ");

        if (!sc.hasNextInt()) {
            System.out.println("Pon un numero.");
            sc.next();
            return;
        }

        int decision = sc.nextInt();
        sc.nextLine();

        if (decision != 1) {
            System.out.println("Te alejaste sin gastar bolas.");
            return;
        }

        Ball bolaUsada = jugador.getmochila().remove(0);
        System.out.println("¡Lanzaste una Ball!");

        boolean exito = bolaUsada.intentoCaptura(salvaje, jugador.getPokedex());
        if (exito) {
            System.out.println("¡Genial! Atrapaste a " + salvaje.getNombre() + " y se guardo en tu Pokedex.");

            if (!jugador.getEquipo().estaLleno()) {
            	String respuesta = "";
            	boolean esSi = false;
                boolean esNo = false;
            	
            	while(!esSi && !esNo) {
	                System.out.print("¿Quieres agregarlo a tu equipo ahora? (s/n): ");
	                respuesta = sc.nextLine().trim().toLowerCase();
	                
	                esSi = "s".equals(respuesta) || "si".equals(respuesta) || "sí".equals(respuesta);
                    esNo = "n".equals(respuesta) || "no".equals(respuesta);
	                
	                if (!esSi && !esNo) {
		                    System.out.println("Opcion invalida. Escribe s/si o n/no.");
		            }
            	}
            	
            	if (esSi) {
            		if (jugador.getEquipo().agregar(salvaje)) {
            			System.out.println(salvaje.getNombre() + " se unio a tu equipo.");
            		}
            	} else {
            		System.out.println(salvaje.getNombre() + " se agregó a tu Creaturedex");
            	}
            }
        } else {
            System.out.println("¡Oh no! " + salvaje.getNombre() + " se libero de la Ball.");
        }

        System.out.println("Bolas restantes: " + jugador.getmochila().size());
    }

    private Criatura generarCriaturaSalvaje() {
        int especie = (int) (Math.random() * 4);
        Criatura criatura;

        if (especie == 0) {
            criatura = new Ponita();
        } else if (especie == 1) {
            criatura = new Larpras();
        } else if (especie == 2) {
            criatura = new Leefeon();
        } else {
            criatura = new Pikaaaa();
        }

        int nivelExtra = (int) (Math.random() * 3);
        if (nivelExtra > 0) {
            criatura.setNivel(criatura.getNivel() + nivelExtra);
            criatura.setPtsVida(criatura.getPtsVida() + nivelExtra * 15);
            criatura.setAtaque(criatura.getAtaque() + nivelExtra * 5);
        }

        return criatura;
    }
}