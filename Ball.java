package monsterCollector;

import java.util.Random;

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

	public double chancePorcentaje(Criatura salvaje) {
		double chance = 0.8 * this.probabilidad;
		
		if(salvaje != null) {
			double ajusteNivel = 1.0 - ((salvaje.getNivel() - 1) * 0.02);
			double vidaRelativa = Math.max(0.0, Math.min(1.0, salvaje.getPtsVida() / 200.0));
			double ajusteVida = 1.15 - (vidaRelativa * 0.15);
			chance = chance * ajusteNivel * ajusteVida;
		}
		
		if (chance < 0.25) {
			chance = 0.25;
		} else if (chance > 0.95) {
			chance = 0.95;
		}
		return chance;
	}
	
	public boolean calcularChance(Criatura salvaje) {
		return Math.random() < chancePorcentaje(salvaje);
	}
	
	public boolean intentoCaptura(Criatura salvaje, EnciclopediaCriaturas enciclopedia) {
		this.captura = false;
		this.criaturaAtrapada = null;

		if (salvaje == null || enciclopedia == null) {
			return false;
		}

		boolean atrapado = calcularChance(salvaje);
		if (atrapado) {
			this.captura = true;
			this.criaturaAtrapada = salvaje;
			enciclopedia.registrarCriatura(salvaje);
		}
		return atrapado;
	}
	
}

