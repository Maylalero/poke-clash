package Pokeclash;

import java.util.ArrayList;
import java.util.List;

public class Creaturedex {

	public List<Criatura> criaturasAtrapadas = new ArrayList<>();

	public void registrarCriatura(Criatura c) {
		if (c != null) {
			criaturasAtrapadas.add(c);
		}
	}

	public List<Criatura> getCriaturasAtrapadas() {
		return new ArrayList<>(criaturasAtrapadas);
	}

	public boolean estaVacia() {
		return criaturasAtrapadas.isEmpty();
	}

	public int cantidad() {
		return criaturasAtrapadas.size();
	}

	public Criatura obtener(int indice) {
		if (indice >= 0 && indice < criaturasAtrapadas.size()) {
			return criaturasAtrapadas.get(indice);
		}
		return null;
	}

	public List<Criatura> buscarPorNombre(String nombre) {
		List<Criatura> encontrados = new ArrayList<>();
		if (nombre == null) {
			return encontrados;
		}
		String texto = nombre.trim().toLowerCase();
		for (int i = 0; i < criaturasAtrapadas.size(); i++) {
			Criatura c = criaturasAtrapadas.get(i);
			if (c != null && c.getNombre().toLowerCase().contains(texto)) {
				encontrados.add(c);
			}
		}
		return encontrados;
	}

	public List<Criatura> buscarPorTipo(String tipo) {
		List<Criatura> encontrados = new ArrayList<>();
		if (tipo == null) {
			return encontrados;
		}
		String texto = tipo.trim().toLowerCase();
		for (int i = 0; i < criaturasAtrapadas.size(); i++) {
			Criatura c = criaturasAtrapadas.get(i);
			if (c != null && c.getTipo().toLowerCase().contains(texto)) {
				encontrados.add(c);
			}
		}
		return encontrados;
	}
}
