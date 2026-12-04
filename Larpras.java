package pokeclash;

public class Larpras extends Criatura implements InAgua{

	public Larpras(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		super(nombre, tipo, nivel, ptsVida, ataque, exp, velocidad, defensa);
	}
	
	public Larpras() {
		super("Larpras", "Agua", 1, 200, 60, 0, 25, 45);
	}

	@Override
	protected void atacarPlacaje() {
		System.out.println("Larpras usó Placaje.");
	}

	@Override
	protected void araniazo() {
		System.out.println("Larpras usó Araniazo.");		
	}

	@Override
	protected void atacarMordizco() {
		System.out.println("Larpras usó Mordizco.");		
	}
//===================================================================
	@Override
	public void atacarHidroBomba() {
		System.out.println("Larpras usó Hidro Bomba");
		
	}

	@Override
	public void atacarBurbuja() {
		System.out.println("Larpras usó Burbuja");
		
	}

	@Override
	public void atacarPistolaAgua() {
		System.out.println("Larpras usó Pistola Agua");
		
	}
//===================================
	@Override
	protected void subirNivel() {
		if(exp >= 100) {
			nivel++;
			ptsVida += 20;
			ataque += 15;
			exp = 0;
		}
		System.out.println("¡¡" +nombre + " ha subido a nivel " + nivel +"!!");
	}

}
