package exercicioaula7;

import java.time.LocalDate;

public class Moto extends Veiculo {
	private int cilindradas;

	public Moto(String modelo, double valorCobrado, LocalDate dataConserto, Propietario propietario, int cilindradas) {
		super(modelo, valorCobrado, dataConserto, propietario);
		this.cilindradas = cilindradas;
	}

	public double lavarVeiculo () {
		return valorCobrado;
	}
	
	public double trocarOleo () {
		return valorCobrado;
	}
	
	public double revisao () {
		return valorCobrado;
	}
}
