package exemplos;

public class TesteAtleta {

	public static void main(String[] args) {
		
		Pais pais1 = new Pais("Brasil");
		Pais pais2 = new Pais("EUA");
		Atleta at1 = new Atleta("Lucas", 59, pais2);
		Atleta at2 = new Atleta("Pedro", 75, pais1);
		Atleta at3 = new Atleta("Rodrigo", 90, pais1);

		System.out.println("Lutador: "+ at1.getNome()+"\nPaís: "+at1.getPais()
		.getNome()+"\n"+at1.verificaSituacao()+"\nModalidade:"+at1.getModalidade());
		System.out.println("==================================================");
		
		System.out.println("Lutador: "+ at2.getNome()+"\nPaís: "+at2.getPais()
		.getNome()+"\n"+at2.verificaSituacao()+"\nModalidade:"+at2.getModalidade());
		System.out.println("==================================================");

		
		System.out.println("Lutador: "+ at3.getNome()+"\nPaís: "+at3.getPais()
		.getNome()+"\n"+at3.verificaSituacao()+"\nModalidade:"+at3.getModalidade());
		System.out.println("==================================================");

		
		System.out.println("Total Participantes:"+Atleta.getTotalParticipantes());
	}

}
