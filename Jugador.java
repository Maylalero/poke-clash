package Pokeclash;
//glep no entendi que hace esta clase pero creo que es para el jugador que va a capturar criaturas y entrenarlas
import java.util.ArrayList;
import java.util.List;

public class Jugador {
	private String nickname;
	private Equipo equipo;
	private Creaturedex pokedex;
	private List<Ball> mochila;
	
	
	
	public Jugador(String nickname, int cantInicioPokebolas) {
		this.setNickname(nickname);
		this.pokedex = new Creaturedex();
		this.equipo = new Equipo();
		this.mochila = new ArrayList<>();
		
		for (int i = 0; i < cantInicioPokebolas; i++) {
			this.mochila.add(new Ball());
		}
	}
	public String getNickname() {
		return nickname;
	}
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	public Equipo getEquipo() {
		return equipo;
	}
	public void setEquipo(Equipo equipo) {
		this.equipo = equipo;
	}
	public Creaturedex getPokedex() {
		return pokedex;
	}
	public void setPokedex(Creaturedex pokedex) {
		this.pokedex = pokedex;
	}
	public List<Ball> getmochila() {
		return mochila;
	}
	public void setmochila(List<Ball> mochila) {
		this.mochila = mochila;
	}
	
	
	
}
