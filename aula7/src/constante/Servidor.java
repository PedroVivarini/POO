package constante;

//o final serve para tornar a classe imutavel
//(não pode ter fiho
public class Servidor {
	protected String nome;
	protected String lotacao;
	//Não posso modificar ( fica constante)
	protected final String LOTACAO = "BRASILIA";

	public Servidor(String nome, String lotacao) {
		super();
		this.nome = nome;
		this.lotacao = lotacao;
	}

	// o final no método serve para não permitir a sobreescrita
	//eu não posso fazer override nesse método
	//os filhos não podem mexer
	public final void imprimirRelatorio() {
		System.out.println("Relatório impresso");

	}
}
