package listas;

public class ExemploVarArgs {

	public static void main(String[] args) {
		System.out.println("Resultado da Soma" + calcularSoma(10, 20, 30, 50, 2));

	}
	//varargs
	// três pontinhos siguinifica que pode
	// passar quantos parametros quiser
	//se tiver mais um int antes do varargs ele pega o primeiro número
	public static int calcularSoma(int numero, int... numeros) {
		int soma = 0;
		for (int i : numeros) {
			soma += i;
		}
		return soma;
	}

}
