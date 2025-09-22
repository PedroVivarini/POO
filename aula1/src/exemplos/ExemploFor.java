package exemplos;

public class ExemploFor {

	public static void main(String[] args) {
		for (int i = 1; i <= 10 ; i++) {		//for = para
			if (i == 5 || i==6) {				// if = se
				continue;
			}
			System.out.println(i);
			
		}
	}

}
