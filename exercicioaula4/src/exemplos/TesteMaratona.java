package exemplos;

public class TesteMaratona {

	public static void main(String[] args) {
		AtletaAmador amador1 = new AtletaAmador("Pedro", "M", 17, 1.80, false);
		AtletaProfissional prof1 = new AtletaProfissional("Victor", "M", 22, 1.90, 80.0);
		AtletaProfissional prof2 = new AtletaProfissional("Adryan", "M", 24, 1.70, 75.0);
		
		
		System.out.println("Dados do atleta amador:"+amador1+amador1.verificaSituacao());
		System.out.println("Dados do atleta profissional:"+prof1+"\n"+prof1.verificaSituacao()
		+prof2+"\n"+prof2.verificaSituacao());
		
		
	}
			
    
	}


