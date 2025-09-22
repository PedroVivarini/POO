package valendo10;

public class AnimalEstimacao implements Animal{
	private String nome;
	private double idade;
	
	
	public AnimalEstimacao(String nome, double idade) {
		super();
		this.nome = nome;
		this.idade = idade;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public double getIdade() {
		return idade;
	}


	public void setIdade(double idade) {
		this.idade = idade;
	}


	@Override
	public void animal() {
		// TODO Auto-generated method stub
		
	}
	
	
}
