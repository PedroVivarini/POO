package exemplos;

public class Produto {
	private int codigo;
	private String descricao;
	private double preco;
	
	// unica forma de passar valor pro codigo privado
	// é pelo getters and setters


	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo; 	 	//this referencia do atributo
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	
}
