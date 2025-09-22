package exemplos;

import java.util.Map;
import java.util.TreeMap;

public class Exercicio {

	public static void main(String[] args) {
		TreeMap<String, String> estados = new TreeMap<>();
		estados.put("Fiat", "Sienna");
		estados.put("BWD", "sla");
		estados.put("BMW", "x11");
		estados.put("VOLKS", "voyage");
		
		
		//Imprimir Chave
//		System.out.println("************Chave***********");
//		for (String  chave : estados.keySet()) {
//			System.out.println(chave);
//		}
		
//		//imprimir Valor
//		System.out.println("************Valor***********");
//		for (String valor : estados.values()) {
//			System.out.println(valor);
//		}
		
		
		for (Map.Entry<String, String>dados : estados.entrySet()) {
			System.out.println(dados.getKey() + "-"+ dados.getValue());
		}
		
		
		
		
	}

}