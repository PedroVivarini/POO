package heranca;

public class Diretor extends Funcionario{
	private String tipo;
	private double adicional;
	
	public Diretor(int id, String nome, String telefone, String emial, double salario, String tipo, double adicional) {
		super(id, nome, telefone, emial, salario);
		this.tipo = tipo;
		this.adicional = adicional;
	}
	
	
	@Override
	public String toString() {
		return super.toString() + "\nTipo:" +tipo + "\nAdicional:" + adicional;
	}
	
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getAdicional() {
		return adicional;
	}

	public void setAdicional(double adicional) {
		this.adicional = adicional;
	}
	
	
	//sobreescrita
	//@Override
	public double calcularFolha () {
		return super.calcularFolha () + adicional;
	}
	
}
