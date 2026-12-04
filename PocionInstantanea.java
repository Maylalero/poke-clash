package monsterCollector;
//objetos de pocion instantanea que se pueden usar para curar a las criaturas :sofia 
public class PocionInstantanea {
	private final String nombre;
	private final int vida;

	public PocionInstantanea() {
		this.nombre = "Pocion instantanea";
		this.vida = 100;
	}

	public String getNombre() {
		return nombre;
	}

	public int getVida() {
		return vida;
	}
}