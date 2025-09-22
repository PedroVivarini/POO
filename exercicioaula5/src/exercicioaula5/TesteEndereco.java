package exercicioaula5;

public class TesteEndereco {

	public static void main(String[] args) {
		
		
		Estado estado = new Estado("Rio de Janeiro", "RJ");
		Cidade cidade = new Cidade("Petropolis", estado );
		Contato contato = new Contato("Pedro", new Telefone[2]);
		Endereco endereco = new Endereco("14 Bis", "Centro", "25625170", cidade);
		Telefone telefone1 = new Telefone("24988592333");
		Telefone telefone2 = new Telefone("24999393999");

		System.out.println(contato.toString());
		System.out.println(endereco.toString());
		System.out.println(telefone1.toString());
		System.out.println(telefone2.toString());

	}

}
