package exercicioaula7;

public class Propietario {
	private String nome;

	public Propietario(String nome) {
		super();
		this.nome = nome;
	}

	@Override
	public String toString() {
		return  nome ;
	}

	public String getNome() {
		return nome;
	}
	
	
}
