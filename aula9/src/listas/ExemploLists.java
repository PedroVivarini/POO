package listas;

import java.util.ArrayList;
import java.util.List;

public class ExemploLists {

	public static void main(String[] args) {
		List<String> cores = new ArrayList<>();
		cores.add("Azul");
		cores.add("Branco");
		cores.add("Cinza");
		cores.add("Preto");
//		cores.add(1000);  no caso marquei a Lista como String "List<String>" entao numero ele nao vai deixar ter na lista
		System.out.println(cores);

		List<Integer> numeros = new ArrayList<>(); // Nessa aqui criei a lista como inteiro, entao ele aceita numeros
		numeros.add(1000);
		System.out.println(numeros);

		List<String> outrasCores = new ArrayList<>(); // Nesse caso ele adiciona outra cor numa lista nova
		outrasCores.add("Roxo");

		outrasCores.addAll(cores); // e aqui ele adiciona essa lista nova dentro da lista anterior
		System.out.println(outrasCores);
		System.out.println(outrasCores.get(1)); // Aqui ele coloca um metodo"(outrasCores.get('indice'))" pra poder
												// selecionar qual item da lista quero que ele mostre
		System.out.println("Tamanho:" + outrasCores.size()); // Conta quantos elemtnos tem na lista
		// System.out.println("Remover:"+outrasCores.remove()); // remove um item
		System.out.println("Tem azul na lista? " + (outrasCores.contains("Azul") ? "Sim" : "Não")); // pergunta se tem
																									// tal item na lista

//	for (int i = 0; i < outrasCores.size(); i++) {  //aqui é pra listar todos os elemtnos da lista sem mostrar eles como um vetor(tipo ai em cima com o [])
//		System.out.println(outrasCores.get(i));

		for (String cor : outrasCores) { // forma mais "rapida" de fazer a mesma coisa do de cima
			System.out.println(cor);

		}

	}

}
