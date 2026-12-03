package Pokeclash;
//glep aqui van las criaturas que se pueden capturar y entrenar
public class Criatura {
	private String nombre;
	private String tipo;
	private int nivel;
	private int ptsVida;
	private int ataque;
	
	public Criatura(String nombre, String tipo, int nivel, int ptsVida, int ataque) {
		this.nombre = nombre;
		this.tipo = tipo;
		this.nivel = nivel;
		this.ptsVida = ptsVida;
		this.ataque = ataque;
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
	
	
	
	
}
