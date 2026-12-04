package monsterCollector;

public class Larpras extends Criatura implements InAgua{

	public Larpras(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		super(nombre, tipo, nivel, ptsVida, ataque, exp, velocidad, defensa);
	}
	
	public Larpras() {
		super("Larpras", "Agua", 1, 200, 60, 0, 25, 45);
	}

	//==========================================================

	private String[] misNombres = {"Placaje", "Araniazo", "Mordisco", "Hidro Bomba", "Burbuja", "Pistola Agua"};
	private String[] misTipos = {"Normal", "Normal", "Normal", "Agua", "Agua", "Agua"};
	private int[] misPoderes = {20, 22, 28, 42, 22, 28};
	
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
	        case 3: atacarHidroBomba(); 
	        	break;
	        case 4: atacarBurbuja(); 
	        	break;
	        case 5: atacarPistolaAgua(); 
	        	break;
	    }
	}
	
		//==========================================================
	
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
