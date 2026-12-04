package monsterCollector;

public class Jugador {
    private String nickname;
    private Equipo equipo;
    private EnciclopediaCriaturas enciclopedia;
    private Ball[] mochila;
    private int cantidadBolas;
    private int pociones = 3;
    private int caramelos = 3;

    public Jugador(String nickname, int cantInicioBolas) {
        this.setNickname(nickname);
        this.enciclopedia = new EnciclopediaCriaturas();
        this.equipo = new Equipo();
        int capacidad = Math.max(0, cantInicioBolas);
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

    public EnciclopediaCriaturas getEnciclopedia() {
        return enciclopedia;
    }

    public void setEnciclopedia(EnciclopediaCriaturas enciclopedia) {
        this.enciclopedia = enciclopedia;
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
    
    public int getPociones() {
        return pociones;
    }

    public void setPociones(int pociones) {
        this.pociones = Math.max(0, pociones);
    }

    public int getCaramelos() {
        return caramelos;
    }

    public void setCaramelos(int caramelos) {
        this.caramelos = Math.max(0, caramelos);
    }
    
    //======================================================
    
    public void agregarBolas(int extra) {
        if (extra <= 0) {
            return;
        }
        int totalActual = this.getCantidadBolas();
        Ball[] actual = this.getMochila();
        Ball[] nuevaMochila = new Ball[totalActual + extra];

        int pos = 0;
        if (actual != null) {
            for (int i = 0; i < actual.length && pos < totalActual; i++) {
                if (actual[i] != null) {
                    nuevaMochila[pos] = actual[i];
                    pos++;
                }
            }
        }

        for (int i = 0; i < extra; i++) {
            nuevaMochila[pos] = new Ball();
            pos++;
        }

        this.setMochila(nuevaMochila);
    }
}

