package exemplos;

public class Atleta implements Olimpiadas {
	private String nome;
	private double peso;
	private String modalidade = "";
	private static int totalParticipantes;
	private Pais pais;

	public Atleta(String nome, double peso, Pais pais) {
		this.nome = nome;
		this.peso = peso;
		this.pais = pais;

	}

	public Pais getPais() {
		return pais;
	}

	public String getNome() {
		return nome;
	}

	public double getPeso() {
		return peso;
	}

	public String getModalidade() {
		return modalidade;
	}

	public void setModalidade(String modalidade) {
		this.modalidade = modalidade;
	}

	public static int getTotalParticipantes() {
		return totalParticipantes;
	}

	@Override
	public String verificaSituacao() {
		if (peso > 90) {
			modalidade = "Peso pesado ";
			totalParticipantes++;
			return "Participará ";
		} else if (peso >= 60 ) {
			modalidade = " Peso Médio ";
			totalParticipantes++;
			return "Participará ";
		} else {
			return "Não Participará ";

		}

	}
}
