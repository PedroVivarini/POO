package heranca;

public class TesteFuncionario {

	public static void main(String[] args) {
		Diretor diretor = new Diretor(1, "Pedro", "23", "P@gmail.com", 8000, "ADM", 1000);
		Gerente gerente = new Gerente(2, "Carlos", "21", "c@gmail.com", 6000, 10);		
		
		
		System.out.println("Dados do diretor:" +diretor.toString());
		System.out.println("Sálario:" + diretor.calcularFolha());	
		
		
		
		
		System.out.println("\nDados do Gerente:" + gerente.toString());
		System.out.println("Sálario:" + gerente.calcularFolha());	
		
				
	}

}
