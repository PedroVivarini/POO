package exercicioluta;

public class Lutador {
	private String nome;
	private Categoria categoria;
	private int idade;
	private double peso;

	public Lutador(String nome, Categoria categoria, int idade, double peso) {
		super();
		this.nome = nome;
		this.categoria = categoria;
		this.idade = idade;
		this.peso = peso;
	}

	public String getNome() {
		return nome;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public int getIdade() {
		return idade;
	}

	public double getPeso() {
		return peso;
	}

	public void definirCategoria() {
		if (peso <= 70.3) {
			categoria = new Categoria(1, "Peso Leve ");
		} else if (peso <= 77.1) {
			categoria = new Categoria(2, "Peso-Meio-Médio ");
		} else if (peso < 83.9) {
			categoria = new Categoria(3, "Peso Médio ");
		} else if (peso <= 93.0) {
			categoria = new Categoria(4, "Peso-Meio-Pesado ");
		} else if (peso <= 120.2) {
			categoria = new Categoria(5, "Peso Pesado ");
		}

	}

}
