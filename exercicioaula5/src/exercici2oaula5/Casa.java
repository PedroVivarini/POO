package exercici2oaula5;

public class Casa extends Imovel{
	private boolean garagem;

	public Casa(String local, double valorMovel, boolean garagem) {
		super(local, valorMovel);
		this.garagem = garagem;
	}

	
}
