package exercicioaula7;

public enum TipoServico {
	OLEO (100), LAVAGEM(50), REVISAO(200);
	
	private double TipoServico;

	private TipoServico(double tipoServico) {
		TipoServico = tipoServico;
	}

	public double getTipoServico() {
		return TipoServico;
	}
	
	
}