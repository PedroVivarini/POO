package revisao;

import java.time.LocalDate;//para importar é CTRL, SHIFT + O

public abstract class Animal {
	protected String nome;
	protected LocalDate dataVacinacao;
	
	
	public Animal(String nome, LocalDate dataVacinacao) {
		super();
		this.nome = nome;
		this.dataVacinacao = dataVacinacao;
	}
	
	public abstract String emitirSom ();
}
