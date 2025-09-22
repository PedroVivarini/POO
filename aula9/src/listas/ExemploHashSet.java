package listas;

import java.util.Set;
import java.util.TreeSet;

public class ExemploHashSet {

	public static void main(String[] args) {
		//set não permite elemesntos duplicados
		
		// hash deixa tudo fora da ordem de inserção
		// Set<String> times = new HashSet<>();
		
		//mantém a ordem dos elementos
		//Set<String> times = new LinkedHashSet<>();
		
		//ordena os elementos//ordem a,b,c,d//1,2,3,4
		Set<String> times =	new TreeSet<>();


		times.add("Flamengo");
		times.add("Flamengo");
		times.add("Corinthians");
		times.add("Vasco");
		times.add("América");
		times.add("Bangu");
		times.add("Botafogo");

		System.out.println(times);

	}

}
