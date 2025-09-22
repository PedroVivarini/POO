package exemplos;

public class Competicao {

	public static void main(String[] args) {
		int idade = 20;
		double altura = 1.65;
		
		if (altura >1.70 || idade > 18) { // (if = se) (|| = ou) (&& = e) (! = not) 
			System.out.println("Competirá");
		} else {							// else = senao
			System.out.println("Não Competirá");
		}
			System.out.println("Fim do programa!");
	}

}
