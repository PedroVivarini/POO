package exercici2oaula5;

public class Apto extends Imovel{
	private int andar;

	public Apto(String local, double valorMovel, int andar) {
		super(local, valorMovel);
		this.andar = andar;
	}

	public void setAndar(int andar) {
		this.andar = andar;
	}

		
}
