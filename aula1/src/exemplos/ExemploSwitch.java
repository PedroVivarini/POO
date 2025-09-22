package exemplos;

public class ExemploSwitch {

	public static void main(String[] args) {
		int avalicao = 2;
		
		switch (avalicao) {					//switch = escolha
		case 0:								// case = caso
			System.out.println("Ruim");		
			break;							// break = pare
		case 1:	
			System.out.println("Regular");
			break;
		case 2:
			System.out.println("Bom");
			break;
			
		default:
			System.out.println("Opção invalida");
			break;
		}
	}

}
