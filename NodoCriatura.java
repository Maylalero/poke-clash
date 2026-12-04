package monsterCollector;

public class NodoCriatura {
    Criatura criatura;
    NodoCriatura siguiente;
    NodoCriatura anterior;

    public NodoCriatura(Criatura criatura) {
        this.criatura = criatura;
        this.siguiente = null;
        this.anterior = null;
    }
}