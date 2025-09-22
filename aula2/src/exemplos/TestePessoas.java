package exemplos;

public class TestePessoas {

	public static void main(String[] args) {
		Pessoa pessoa = new Pessoa();
		// atribuição direta para o atributo
	/*	pessoa.nome = "Pedro";
		pessoa.altura = 1.73;
		pessoa.peso = 75;
	*/
		
		pessoa.setNome("Ana");
		pessoa.setAltura(1.85);
		pessoa.setPeso(78.);
		
		System.out.println("Nome:" + pessoa.getNome());
		System.out.println("Resultado IMC:" + pessoa.resultado());
	}

}
