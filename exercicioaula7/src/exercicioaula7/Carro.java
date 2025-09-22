package exercicioaula7;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;

public class Carro extends Veiculo {
	private String categoria;

	public Carro(String modelo, double valorCobrado, LocalDate dataConserto, Propietario propietario,
			String categoria) {
		super(modelo, valorCobrado, dataConserto, propietario);
		this.categoria = categoria;
	}

	
	public double lavarVeiculo () {
		return valorCobrado;
	}
	
	public double trocarOleo () {
		TipoServico.OLEO.getTipoServico();
		if (dataConserto.getDayOfWeek() == DayOfWeek.SATURDAY) {
			return valorCobrado -= 50;
		}else {
			return valorCobrado;
		}
	}
	
	public double revisao () {
		TipoServico.REVISAO.getTipoServico();
		if (dataConserto.getMonth() == Month.AUGUST){
			return valorCobrado *= 0.90;
		}else {
			return valorCobrado;
		}
	}
}
