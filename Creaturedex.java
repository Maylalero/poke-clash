package Pokeclash;
//glep?
import java.util.ArrayList;
import java.util.List;

public class Creaturedex {
	public List<Criatura> criaturasAtrapadas = new ArrayList<>();
	
	public void registrarCriatura(Criatura c) {
		criaturasAtrapadas.add(c);
	}
	
	public List<Criatura> getCriaturasAtrapadas() {
		return new ArrayList<>(criaturasAtrapadas);
	}
}
