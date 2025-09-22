package exemplos;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class ExemploMap {

	public static void main(String[] args) {
		TreeMap<String, String> estados = new TreeMap<>();
		estados.put("AL", "Alagoas");
		estados.put("RJ", "Rio de Janeiro");
		estados.put("CE", "Ceará");
		estados.put("RS", "Rio Grande do Sul");
		
		
		//Imprimir Chave
		System.out.println("************Chave***********");
		for (String  chave : estados.keySet()) {
			System.out.println(chave);
		}
		
		//imprimir Valor
		System.out.println("************Valor***********");
		for (String valor : estados.values()) {
			System.out.println(valor);
		}
		
		//imprimir Chave e valor
		System.out.println("************Chave e Valor***********");
		for (Map.Entry<String, String>dados : estados.entrySet()) {
			System.out.println(dados.getKey() + "-"+ dados.getValue());
		}
		
		
		
		
	}

}
