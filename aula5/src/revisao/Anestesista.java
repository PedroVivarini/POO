package revisao;

public class Anestesista extends Medico{
	private String tipoAnestesia;

	public Anestesista(String empresa, double valorPago, double valorInss, String nome, int crm, String tipoAnestesia) {
		super(empresa, valorPago, valorInss, nome, crm);
		this.tipoAnestesia = tipoAnestesia;
	}

	@Override
	public String toString() {
		return super.toString()+" tipoAnestesia=" + tipoAnestesia ;
	}

	public String getTipoAnestesia() {
		return tipoAnestesia;
	}

	public void setTipoAnestesia(String tipoAnestesia) {
		this.tipoAnestesia = tipoAnestesia;
	}
	
	@Override
	public double calcularPagamento() {
		return super.calcularPagamento();
	}
}
