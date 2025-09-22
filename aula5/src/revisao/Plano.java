package revisao;

public class Plano {
	protected String empresa;
	protected double valorPago = 80.;
	protected double valorInss = 5;
	
	
	public Plano(String empresa, double valorPago, double valorInss) {
		super();
		this.empresa = empresa;
		this.valorPago = valorPago;
		this.valorInss = valorInss;
	}

	
	

	@Override
	public String toString() {
		return "Plano empresa=" + empresa + ", valorPago=" + valorPago + ", valorInss=" + valorInss ;
	}




	public String getEmpresa() {
		return empresa;
	}


	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}


	public double getValorPago() {
		return valorPago;
	}


	public void setValorPago(double valorPago) {
		this.valorPago = valorPago;
	}


	public double getValorInss() {
		return valorInss;
	}


	public void setValorInss(double valorInss) {
		this.valorInss = valorInss;
	}
	
	public double calcularPagamento () {
		return valorPago *+ 0.95;
	}
}
