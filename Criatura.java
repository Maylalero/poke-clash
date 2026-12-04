package monsterCollector;

public abstract class Criatura {
	protected int numCreaturedex;
	protected String nombre;
	protected String tipo;
	protected int nivel;
	protected int ptsVida;
	protected int ataque;
	protected int exp;
	protected int velocidad;
	protected int defensa;
	protected int maxPtsVida;
	
	protected String[] nombresBase = {"Placaje", "Araniazo", "Mordisco"};
	protected String[] tiposBase = {"Normal", "Normal", "Normal"};
	protected int[] poderBase = {20, 22, 28};
	
	public Criatura(String nombre, String tipo, int nivel, int ptsVida, int ataque, int exp, int velocidad, int defensa) {
		this.nombre = nombre;
		this.tipo = tipo;
		this.nivel = nivel;
		this.ptsVida = ptsVida;
		this.ataque = ataque;
		this.exp = exp;
		this.velocidad = velocidad;
		this.defensa = defensa;
		this.maxPtsVida = ptsVida;
	}

	public Criatura() {
		
	}
	
	
	
	//================================
	
	public int getNumCreaturedex() {
		return numCreaturedex;
	}

	public void setNumCreaturedex(int numCreaturedex) {
		this.numCreaturedex = numCreaturedex;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		this.nivel = nivel;
	}

	public int getPtsVida() {
		return ptsVida;
	}

	public void setPtsVida(int ptsVida) {
		this.ptsVida = ptsVida;
	}

	public int getAtaque() {
		return ataque;
	}

	public void setAtaque(int ataque) {
		this.ataque = ataque;
	}
	
	public int getExp() {
		return exp;
	}
	
	public void setExp(int exp) {
		this.exp = exp;
	}
	
	public int getVelocidad() {
		return velocidad;
	}
	
	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}
	
	public int getDefensa() {
		return defensa;
	}
	
	public void setDefensa(int defensa) {
		this.defensa = defensa;
	}
	
	public int getMaxPtsVida() {
	    return maxPtsVida;
	}

	public void setMaxPtsVida(int maxPtsVida) {
	    if (maxPtsVida > 0) {
	        this.maxPtsVida = maxPtsVida;
	        if (this.ptsVida > this.maxPtsVida) {
	            this.ptsVida = this.maxPtsVida;
	        }
	    }
	}
	
	//===========================================================

	public int cantidadAtaques() {
	    return nombresBase.length;
	}

	public String getNombreAtaque(int i) {
	    return nombresBase[i];
	}

	public String getTipoAtaque(int i) {
	    return tiposBase[i];
	}

	public int getPoderAtaque(int i) {
	    return poderBase[i];
	}

	public void ejecutarAtaque(int i) {
	    if (i == 0) atacarPlacaje();
	    else if (i == 1) araniazo();
	    else if (i == 2) atacarMordizco();
	}
	
	//===========================================================

	protected abstract void atacarPlacaje();
	protected abstract void araniazo();
	protected abstract void atacarMordizco();
	
	protected abstract void subirNivel();
	
	
	
}
