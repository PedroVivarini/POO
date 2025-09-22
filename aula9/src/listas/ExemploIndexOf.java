package listas;

import java.util.List;

public class ExemploIndexOf {

	public static void main(String[] args) {
		// Não perite novos elementos tambèm não permite modeficações
		List<String> setores = List.of("RH", "DP", "Contabilidade");

		setores.set(0, "Financeiro");
		System.out.println(setores);

	}

}
