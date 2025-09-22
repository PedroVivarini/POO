package exercicioluta;

public class Luta {
	private Lutador desafiante;
	private Lutador desafiado;
	private int rounds;
	private boolean comfirmado;
	
	
	public Luta(Lutador desafiante, Lutador desafiado, int rounds, boolean comfirmado) {
		super();
		this.desafiante = desafiante;
		this.desafiado = desafiado;
		this.rounds = rounds;
		this.comfirmado = comfirmado;
	}
	
	public boolean confirmaLuta () {
		return true;
		
	}
	
}
