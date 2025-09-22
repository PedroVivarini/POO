package valendo10;

public class Cachorro extends AnimalEstimacao {
	private String cor;

	public Cachorro(String nome, double idade, String cor) {
		super(nome, idade);
		this.cor = cor;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}
	
	
	public void imprimir() {

	}
}
