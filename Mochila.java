package monsterCollector;
//mochila donde guardaran los objetos que se pueden usar para capturar criaturas y entrenarlas :sofia
public class Mochila {
	private final PocionInstantanea pocionInstantanea;
	private final Dulce dulce;
	private final Huevo huevo;

	public Mochila() {
		this.pocionInstantanea = new PocionInstantanea();
		this.dulce = new Dulce();
		this.huevo = new Huevo();
	}

	public PocionInstantanea getPocionInstantanea() {
		return pocionInstantanea;
	}

	public Dulce getDulce() {
		return dulce;
	}

	public Huevo getHuevo() {
		return huevo;
	}
}