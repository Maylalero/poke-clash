package pokeclash;

public class Ponita extends Criatura implements InFuego{

	public Ponita(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		super(nombre, tipo, nivel, ptsVida, ataque, exp, velocidad, defensa);
	}
	
	public Ponita() {
		super("Ponita", "Fuego", 1, 200, 50, 0, 65, 40	);
	}

	@Override
	protected void atacarPlacaje() {
		System.out.println("Ponita usó placaje.");
		
	}

	@Override
	protected void araniazo() {
		System.out.println("Ponita usó araniazo.");
		
	}

	@Override
	protected void atacarMordizco() {
		System.out.println("Ponita usó mordizco.");
		
	}
//==================================================
	@Override
	public void atacarPunioFuego() {
		System.out.println("Ponita usó Punio Fuego.");
		
	}

	@Override
	public void atacarLanzallamas() {
		System.out.println("Ponita usó Lanzallamas.");
		
	}

	@Override
	public void atacarDiaSoleado() {
		System.out.println("Ponita usó Dia Soleado.");
		
	}

	@Override
	public void atacarAscuas() {
		System.out.println("Ponita usó Ascuas.");
		
	}
	
	//=====================================================
	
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
