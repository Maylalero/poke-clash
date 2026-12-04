package monsterCollector;

public class Leefeon extends Criatura implements InPlanta{

	public Leefeon(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		super(nombre, tipo, nivel, ptsVida, ataque, exp, velocidad, defensa);
		
	}
	
	public Leefeon() {
		super("Leefeon", "Planta", 1, 200, 55, 0, 50, 30);
	}
	//==========================================================

	private String[] misNombres = {"Placaje", "Araniazo", "Mordisco",  "Drenaje", "Tormenta de Hojas", "Somnifero"};
	private String[] misTipos = {"Normal", "Normal", "Normal", "Planta", "Planta", "Planta"};
	private int[] misPoderes = {20, 22, 28,  28, 42, 0};
	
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
	        case 3: atacarDrenaje(); 
	        	break;
	        case 4: atacarTormentaDeHojas(); 
	        	break;
	        case 5: atacarSomnifero(); 
	        	break;
	    }
	}
	
	//==========================================================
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
