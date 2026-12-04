package monsterCollector;

public class Plika extends Criatura implements InElectrico{

	public Plika(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		super(nombre, tipo, nivel, ptsVida, ataque, exp, velocidad, defensa);
	}

	public Plika() {
		super("Plika", "Electrico", 1, 200, 55, 0, 60, 25);
	}

	//==========================================================

	private String[] misNombres = {"Placaje", "Araniazo", "Mordisco", "Trueno", "Impactrueno", "Alto Voltaje"};
	private String[] misTipos = {"Normal", "Normal", "Normal", "Electrico", "Electrico", "Electrico"};
	private int[] misPoderes = {20, 22, 28, 45, 30, 38};
	
	@Override
	public int cantidadAtaques() {
	    return misNombres.length;
	}

	@Override
	public String getNombreAtaque(int i) {
	    return misNombres[i];
	}

	@Override
	public String getTipoAtaque(int i) {
	    return misTipos[i];
	}

	@Override
	public int getPoderAtaque(int i) {
	    return misPoderes[i];
	}

	@Override
	public void ejecutarAtaque(int i) {
	    if (i < 3) {
	        super.ejecutarAtaque(i);
	        return;
	    }
	    switch (i) {
	        case 3: atacarTrueno(); 
	        	break;
	        case 4: atacarImpactrueno(); 
	        	break;
	        case 5: atacarAltoVoltaje(); 
	        	break;
	    }
	}
	
	//==========================================================
	
	@Override
	protected void atacarPlacaje() {
		System.out.println("Plika usó Placaje.");
		
	}

	@Override
	protected void araniazo() {
		System.out.println("Plika usó Araniazo.");
		
	}

	@Override
	protected void atacarMordizco() {
		System.out.println("Plika usó Mordizco.");
		
	}
//=============================================================================
	@Override
	public void atacarTrueno() {
		System.out.println("Plika usó Trueno.");
		
	}

	@Override
	public void atacarImpactrueno() {
		System.out.println("Plika usó Impactrueno.");
		
	}

	@Override
	public void atacarAltoVoltaje() {
		System.out.println("Plika usó Alto Voltaje.");
		
	}

//==========================================================

	@Override
	protected void subirNivel() {
	    if (exp >= 100) {
	        nivel++;
	        maxPtsVida += 20;
	        ptsVida += 20;
	        if (ptsVida > maxPtsVida) {
	            ptsVida = maxPtsVida;
	        }
	        ataque += 15;
	        exp = 0;
	        System.out.println("¡¡" + nombre + " ha subido a nivel " + nivel + "!!");
	    }
	}
}
