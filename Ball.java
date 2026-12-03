package Pokeclash;
//glep 
import java.util.Random;
//son las pokebolas que se usan para capturar criaturas salvajes
public class Ball {
	private boolean captura = false;
	private double probabilidad = 1;
	private Criatura criaturaAtrapada = null;
	
	public Ball() {
	}

	public boolean isCaptura() {
		return captura;
	}

	public void setCaptura(boolean captura) {
		this.captura = captura;
	}

	public double getProbabilidad() {
		return probabilidad;
	}

	public void setProbabilidad(int probabilidad) {
		this.probabilidad = probabilidad;
	}
	
	public Criatura getCriaturaAtrapada() {
		return criaturaAtrapada;
	}

	public void setCriaturaAtrapada(Criatura criaturaAtrapada) {
		this.criaturaAtrapada = criaturaAtrapada;
	}
	//================================

	public boolean calcularChance(Criatura salvaje) {
		return Math.random() <(0.5*this.probabilidad);
	}
	
	public boolean intentoCaptura(Criatura salvaje, Creaturedex pokedex) {
		captura = calcularChance(salvaje);
		
		if(captura) {
			this.captura = true;
			this.criaturaAtrapada = salvaje;
			pokedex.registrarCriatura(salvaje);
		}
		return captura;
	}
	
	
	
}

