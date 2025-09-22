package exemplos;

import javax.swing.JOptionPane;

public class Comparar {

	public static void main(String[] args) {	// o escreva do portugol 
		int num1 = 10, num2= 5;
		String resultado;
/*		
		
		if (num1 > num2) {
			System.out.println("Num1 maior");
		} else if(num2 > num1){
			System.out.println("num2 maior");		
		} else {
			System.out.println("Iguais");
		}
*/		
		//TERNÀRIO  if e else de forma reduzida(para blocos pequenos// ? =  fim do teste
		//System.out.println(num1 > num2 ? "Num1 maior" : num2 > num1 ? "num2 maior": "iguais");
		resultado = (num1 > num2 ? "Num1 maior" : num2 > num1 ? "num2 maior": "iguais");
		System.out.println(resultado);
		JOptionPane.showConfirmDialog(null, resultado); // outra forma de escreva
	}

}
