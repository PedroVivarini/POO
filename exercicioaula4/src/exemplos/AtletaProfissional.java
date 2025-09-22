package exemplos;

public class AtletaProfissional extends Maratona{
	private double peso;

	public AtletaProfissional(String nome, String sexo, int idade, double altura, double peso) {
		super(nome, sexo, idade, altura);
		this.peso = peso;
	}
	
	

	@Override
	public String toString() {
		return super.toString()+"\nAtletaProfissional \npeso=" + peso ;
	}



	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}
	
}
