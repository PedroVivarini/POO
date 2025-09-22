package revisao;

public class Medico extends Plano {
	protected String nome;
	protected int crm;
	
	public Medico(String empresa, double valorPago, double valorInss, String nome, int crm) {
		super(empresa, valorPago, valorInss);
		this.nome = nome;
		this.crm = crm;
	}

	@Override
	public String toString() {		//quando quiser pegar os dados do pai puxa o (super)
		return super.toString()+ "nome=" + nome + ", crm=" + crm ;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getCrm() {
		return crm;
	}

	public void setCrm(int crm) {
		this.crm = crm;
	}
	
	public double calcularPagamento() {
		return super.calcularPagamento () * 1.10;
	}
	
}
