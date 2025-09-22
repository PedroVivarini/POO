package listas;

import java.util.List;
import java.util.Arrays;

public class ExemploArrays {

	public static void main(String[] args) {
		//não pode adicionar novos elementos
		//mas permite alterar um elemento
		//não preciso da news 
		List<String> animais = Arrays.asList("Gato","Cachorro","Tigre");
		
		animais.set(0,  "Coruja"); //jeito de alterar
								  //so dar pra alterar um por um
		System.out.println(animais);
		
	}

}
