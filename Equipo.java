package Pokeclash;
//esto lo hizo leslie son los equipos de las criaturas que se pueden capturar y entrenar
public class Equipo {
	private Criatura[] miembros;
	private int ocupados;

	public Equipo() {
		miembros = new Criatura[3];
		ocupados = 0;
	}

	public boolean agregar(Criatura c) {
		if (c == null || ocupados >= 3 || contiene(c)) {
			return false;
		}
		miembros[ocupados] = c;
		ocupados++;
		return true;
	}

	public boolean cambiarIntegrante(int indice, Criatura nueva) {
		if (nueva == null || indice < 0 || indice >= ocupados || contiene(nueva)) {
			return false;
		}
		miembros[indice] = nueva;
		return true;
	}

	public boolean quitarIntegrante(int indice) {
		if (indice < 0 || indice >= ocupados) {
			return false;
		}
		for (int i = indice; i < ocupados - 1; i++) {
			miembros[i] = miembros[i + 1];
		}
		miembros[ocupados - 1] = null;
		ocupados--;
		return true;
	}

	public Criatura obtenerCriatura(int indice) {
		if (indice < 0 || indice >= ocupados) {
			return null;
		}
		return miembros[indice];
	}

	public boolean contiene(Criatura c) {
		if (c == null) {
			return false;
		}
		for (int i = 0; i < ocupados; i++) {
			if (miembros[i] == c) {
				return true;
			}
		}
		return false;
	}

	public boolean estaVacio() {
		return ocupados == 0;
	}

	public boolean estaLleno() {
		return ocupados >= 3;
	}

	public void vaciarEquipo() {
		for (int i = 0; i < ocupados; i++) {
			miembros[i] = null;
		}
		ocupados = 0;
	}

	public void mostrar() {
		if (ocupados == 0) {
			System.out.println("No tienes criaturas en el equipo.");
			return;
		}
		System.out.println("--- Equipo (max 3) ---");
		for (int i = 0; i < ocupados; i++) {
			Criatura c = miembros[i];
			System.out.println((i + 1) + ". " + c.getNombre() + " | Tipo: " + c.getTipo() + " | Nv: " + c.getNivel() + " | HP: " + c.getPtsVida() + " | ATQ: " + c.getAtaque());
		}
	}

	public Criatura[] getMiembros() {
		return miembros;
	}

	public int getOcupados() {
		return ocupados;
	}
}