package exercici2oaula5;

public class TestePropietario {

	public static void main(String[] args) {
		
		Imovel imovel = new Imovel("Petropolis", 180000.);
		Casa casa = new Casa("14 Bis", 180000., false);
		
		
		System.out.println(casa);
		
		System.out.println(casa);
		
		
		System.out.printf("Valor do ITBI: %.2f\n",casa.calcularImpostoVenda());

	}

}
