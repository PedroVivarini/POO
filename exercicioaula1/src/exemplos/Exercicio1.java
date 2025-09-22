package exemplos;

public class Exercicio1 {
	// Faça um programa que percorra números entre 0 e 30 e exiba a quantidade de
	// números pares e impares

	public static void main(String[] args) {
		int pares = 0, impares = 0;
		for (int i = 0; i <= 30; i++) {
			if (i % 2 == 0) {
				pares++;
			} else {
				impares++;
			}

		}
		System.out.println("Quantidade de números pares: " + pares);
		System.out.println("Quantidade de números ímpares: " + impares);
	}
}
