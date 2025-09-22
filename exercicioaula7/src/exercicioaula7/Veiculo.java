package exercicioaula7;

import java.time.LocalDate;

public abstract class Veiculo implements Oficina{
	protected String modelo;
	protected double valorCobrado;
	protected LocalDate dataConserto;
	protected Propietario propietario;
	
	public Veiculo(String modelo, double valorCobrado, LocalDate dataConserto, Propietario propietario) {
		super();
		this.modelo = modelo;
		this.valorCobrado = valorCobrado;
		this.dataConserto = dataConserto;
		this.propietario = propietario;
	}
	@Override
	public String toString() {
		return "modelo: "+ modelo +"\n"+"Data do Conserto: "+ dataConserto ;
	}
	public String getModelo() {
		return modelo;
	}
	public double getValorCobrado() {
		return valorCobrado;
	}
	public LocalDate getDataConserto() {
		return dataConserto;
	}
	public Propietario getPropietario() {
		return propietario;
	}
	
	
	@Override
	public double lavarVeiculo() {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public double trocarOleo() {
		// TODO Auto-generated method stub
		return 0;
	}
	@Override
	public double revisao() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
}
