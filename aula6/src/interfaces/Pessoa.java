package interfaces;

public class Pessoa implements Tributos {
	private String nome;
	private double rendimento;
	
	
	
	@Override
	public double calcularImpostoRenda() {
		return rendimento * irPessoaFisica;
	}
	@Override
	public double calcularIcms() {
		return 0;
	}
	@Override
	public double calcularIpi() {
		// TODO Auto-generated method stub
		return 0;
	}
}
