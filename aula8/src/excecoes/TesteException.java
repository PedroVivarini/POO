package excecoes;

public class TesteException {


	

	public static int calcular(int a, int b) {
		if(b==0) {
			throw new ArithmeticException("Divisão por zero!");
	}		
		return a/b;
	}
}

