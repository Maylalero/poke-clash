package pokeclash;

public class Pikaaaa extends Criatura implements InElectrico{

	public Pikaaaa(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		super(nombre, tipo, nivel, ptsVida, ataque, exp, velocidad, defensa);
	}

	public Pikaaaa() {
		super("Pikaaaa", "Electrico", 1, 200, 55, 0, 60, 25);
	}

	@Override
	protected void atacarPlacaje() {
		System.out.println("Pikaaaa usó Placaje.");
		
	}

	@Override
	protected void araniazo() {
		System.out.println("Pikaaaa usó Araniazo.");
		
	}

	@Override
	protected void atacarMordizco() {
		System.out.println("Pikaaaa usó Mordizco.");
		
	}
//=============================================================================
	@Override
	public void atacarTrueno() {
		System.out.println("Pikaaaa usó Trueno.");
		
	}

	@Override
	public void atacarImpactrueno() {
		System.out.println("Pikaaaa usó Impactrueno.");
		
	}

	@Override
	public void atacarAltoVoltaje() {
		System.out.println("Pikaaaa usó Alto Voltaje.");
		
	}

//==========================================================

	@Override
	protected void subirNivel() {
		// TODO Auto-generated method stub
		
	}
}
