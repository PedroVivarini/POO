package revisao;

public class Pediatra extends Medico {
	private boolean aplicaVacina;

	public Pediatra(String empresa, double valorPago, double valorInss, String nome, int crm, boolean aplicaVacina) {
		super(empresa, valorPago, valorInss, nome, crm);
		this.aplicaVacina = aplicaVacina;
	}

	@Override
	public String toString() {							//? diferente
		return super.toString() + " Aplica Vacina:" + (aplicaVacina? "Aplica a Vacina":"Não aplica");
	}

	public boolean isAplicaVacina() {
		return aplicaVacina;
	}

	public void setAplicaVacina(boolean aplicaVacina) {
		this.aplicaVacina = aplicaVacina;
	}
	
	@Override
	public double calcularPagamento() {
		return super.calcularPagamento();
	}
	
}
