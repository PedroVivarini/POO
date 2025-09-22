package listas;

import java.util.ArrayList;
import java.util.List;

public class TesteCliente {

	public static void main(String[] args) {
		Cliente cliente1 = new Cliente("Ana", "ana@gmmail.com");
		Cliente cliente2 = new Cliente("Marcos", "marcos@gmmail.com");
		Cliente cliente3 = new Cliente("Carlos", "carlos@gmmail.com");

		List<Cliente> clientes = new ArrayList<>();
		clientes.add(cliente1);
		clientes.add(cliente2);
		clientes.add(cliente3);
		
		//rodar pra percorrer os clientes 
		for (Cliente c : clientes) {
			System.out.println(c.getNome () + "-"+c.getEmail());
			
		}
	}

}
