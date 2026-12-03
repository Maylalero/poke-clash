package Pokeclash;
//son los huevos que se pueden eclosionar para obtener una criatura al azar
public class Huevo {
	private final String nombre;
	private Criatura criaturaEclosionada;

	public Huevo() {
		this.nombre = "Huevo";
		this.criaturaEclosionada = null;
	}

	public String getNombre() {
		return nombre;
	}

	public Criatura getCriaturaEclosionada() {
		return criaturaEclosionada;
	}
}
