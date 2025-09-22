package exemplos;

import java.util.Scanner;

public class TesteConta {

	public static void main(String[] args) {
		// Criar um novo objeto - instância
		Conta conta1 = new Conta();
		Scanner sc = new Scanner(System.in); // como se fosse o leia 
		
		
		System.out.println("Digite o número da conta:");
		int numero = sc.nextInt();
		
		System.out.println("Digite o titular da conta:");
		String titular = sc.next();

		System.out.println("Digite o saldo inicial:");
		double saldo = sc.nextDouble();

		
		conta1.numero = numero;
		conta1.titular = titular;		
		conta1.saldo = saldo;
		
		System.out.println("Digite o valor do deposito:");
		double ValorDeposito = sc.nextDouble();
		conta1.deposito(ValorDeposito);
		
		System.out.println("Digite o valor do saque:");
		double ValorSaque = sc.nextDouble();
		

		if (conta1.saque(ValorSaque)) {
			System.out.println("Saque efetuado!");
		} else {
			System.out.println("Saque não efetuado");
		}

		System.out.println("Saldo Atual:" + conta1.saldo);

	}

}
