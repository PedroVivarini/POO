package conexao;

import java.util.Scanner;

import intity.Cliente;
import persistence.ClienteDao;

public class TesteInserir {

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Digite o nome:");
			String nome = sc.next();
		
			System.out.println("Digite o telefone:");
			String telefone = sc.next();
		
			System.out.println("Digite o email:");
			String email = sc.next();
			
			Cliente cliente = new Cliente(0, nome, email, telefone);
			
			ClienteDao dao = new ClienteDao();
			
			dao.inserir(cliente);
	}

}
