package pokeclash;

public class Leefeon extends Criatura implements InPlanta{

	public Leefeon(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		super(nombre, tipo, nivel, ptsVida, ataque, exp, velocidad, defensa);
		
	}
	
	public Leefeon() {
		super("Leefeon", "Planta", 1, 200, 55, 0, 50, 30);
	}

	@Override
	protected void atacarPlacaje() {
		System.out.println("Leefeon usó placaje");
		
	}

	@Override
	protected void araniazo() {
		System.out.println("Leefeon usó araniazo");
		
	}

	@Override
	protected void atacarMordizco() {
		System.out.println("Leefeon usó mordizco");
		
	}
//====================================================
	@Override
	public void atacarDrenaje() {
		System.out.println("Leefeon usó Drenaje");
		
	}

	@Override
	public void atacarTormentaDeHojas() {
		System.out.println("Leefeon usó Tormenta de Hojas");
		
	}

	@Override
	public void atacarSomnifero() {
		System.out.println("Leefeon usó Somnifero");		
	}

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
