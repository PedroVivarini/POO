package exercici2oaula5;

public class Imovel {
	protected String local;
	private double valorMovel;
	
	
	public Imovel(String local, double valorMovel) {
		super();
		this.local = local;
		this.valorMovel = valorMovel;
	}
	
	
	@Override
	public String toString() {
		return "Imovel: " + local + " Valor do imóvel: " + valorMovel ;
	}
	
	
	
	public double calcularImpostoVenda () {
		return valorMovel * 0.035;
	}
	
}
