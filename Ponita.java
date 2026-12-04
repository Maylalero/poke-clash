package monsterCollector;

public class Ponita extends Criatura implements InFuego{

	public Ponita(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		super(nombre, tipo, nivel, ptsVida, ataque, exp, velocidad, defensa);
	}
	
	public Ponita() {
		super("Ponita", "Fuego", 1, 200, 50, 0, 65, 40	);
	}
	
	//==========================================================

	private String[] misNombres = {"Placaje", "Araniazo", "Mordisco", "Punio Fuego", "Lanzallamas", "Dia Soleado", "Ascuas"};
	private String[] misTipos = {"Normal", "Normal", "Normal", "Fuego", "Fuego", "Fuego", "Fuego"};
	private int[] misPoderes = {20, 22, 28, 35, 45, 0, 25};
	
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
	        case 3: atacarPunioFuego(); 
	        	break;
	        case 4: atacarLanzallamas(); 
	        	break;
	        case 5: atacarDiaSoleado(); 
	        	break;
	        case 6: atacarAscuas(); 
	        	break;
	    }
	}
	
	//==========================================================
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
