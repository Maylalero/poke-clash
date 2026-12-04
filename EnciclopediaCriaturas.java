package monsterCollector;

public class EnciclopediaCriaturas {
    private NodoCriatura cabeza;
    private NodoCriatura finalNodo;

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void registrarCriatura(Criatura c) {
        if (c == null) {
            return;
        }

        if (c.getNombre() != null) {
            NodoCriatura actual = cabeza;
            while (actual != null) {
                if (actual.criatura != null && actual.criatura.getNombre() != null
                        && actual.criatura.getNombre().equalsIgnoreCase(c.getNombre())) {
                    return;
                }
                actual = actual.siguiente;
            }
        }
        
        NodoCriatura nuevo = new NodoCriatura(c);

        if (estaVacia()) {
            cabeza = nuevo;
            finalNodo = nuevo;
        } else {
            finalNodo.siguiente = nuevo;
            nuevo.anterior = finalNodo;
            finalNodo = nuevo;
        }
    }

    public int contarCriaturas() {
        int contador = 0;
        NodoCriatura temp = cabeza;

        while (temp != null) {
            contador++;
            temp = temp.siguiente;
        }

        return contador;
    }

    public Criatura[] getCriaturasAtrapadas() {
        int total = contarCriaturas();
        Criatura[] arreglo = new Criatura[total];
        NodoCriatura temp = cabeza;
        int i = 0;

        while (temp != null) {
            arreglo[i] = temp.criatura;
            temp = temp.siguiente;
            i++;
        }

        return arreglo;
    }

    public void mostrarCriaturas() {
        if (estaVacia()) {
            System.out.println("Aun no has registrado criaturas en la Creaturedex.");
            return;
        }

        System.out.println("\n--- CREATUREDEX ---");
        NodoCriatura temp = cabeza;
        int i = 1;

        while (temp != null) {
            Criatura c = temp.criatura;
            System.out.println(i + ". " + c.getNombre() + " (Tipo: " + c.getTipo() + ", Nivel: " + c.getNivel() + ")");
            temp = temp.siguiente;
            i++;
        }
    }

    public Criatura buscarPorNombre(String nombre) {
        if (estaVacia() || nombre == null) {
            return null;
        }

        String texto = nombre.trim().toLowerCase();
        NodoCriatura temp = cabeza;

        while (temp != null) {
            if (temp.criatura != null && temp.criatura.getNombre() != null
                    && temp.criatura.getNombre().toLowerCase().contains(texto)) {
                return temp.criatura;
            }
            temp = temp.siguiente;
        }

        return null;
    }
}