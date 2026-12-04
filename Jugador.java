package Pokeclash;

public class Jugador {
    private String nickname;
    private Equipo equipo;
    private Creaturedex pokedex;
    private Ball[] mochila;
    private int cantidadBolas;

    public Jugador(String nickname, int cantInicioPokebolas) {
        this.setNickname(nickname);
        this.pokedex = new Creaturedex();
        this.equipo = new Equipo();
        int capacidad = Math.max(0, cantInicioPokebolas);
        this.mochila = new Ball[capacidad];
        this.cantidadBolas = 0;

        for (int i = 0; i < capacidad; i++) {
            this.mochila[i] = new Ball();
            this.cantidadBolas++;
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

    public Ball[] getMochila() {
        return mochila;
    }

    public void setMochila(Ball[] mochila) {
        if (mochila == null) {
            this.mochila = new Ball[0];
            this.cantidadBolas = 0;
            return;
        }
        this.mochila = mochila;
        int cont = 0;
        for (int i = 0; i < mochila.length; i++) {
            if (mochila[i] != null) {
                cont++;
            }
        }
        this.cantidadBolas = cont;
    }

    public int getCantidadBolas() {
        return cantidadBolas;
    }
}
