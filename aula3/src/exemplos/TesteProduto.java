
/*package exemplos;

public class TesteProduto {

	public static void main(String[] args) {
		Produto produto = new Produto();	//Produto criado em memoria com o NEW
		produto.setCodigo(1);
		produto.setDescricao("Notebook");
		produto.setPreco(2000.);
		
		
		
		System.out.println("Cód."+produto.getCodigo() + "\nDesc." + produto.getDescricao()+
				"\nPreço"+ produto.getPreco());
		
	}

}					REVISÃO DE ONTEM
*/

package exemplos;

import javax.swing.JOptionPane;

public class TesteProduto {

	public static void main(String[] args) {
		Produto produto = new Produto();

		produto.setCodigo(Integer.parseInt(JOptionPane.showInputDialog("Cód.:")));
						//parseInt é para números inteiros
		produto.setDescricao(JOptionPane.showInputDialog("Descrição:"));
						//normal dessa função é Sprint
		produto.setPreco(Double.parseDouble(JOptionPane.showInputDialog("Preço:")));
						//parseDouble quando for um preço ou data
		
		JOptionPane.showMessageDialog(null,"Cód.:" + produto.getCodigo() 
		+ "\nDesc.:"+ produto.getDescricao() + "\nPreço:"
				+ produto.getPreco());
				
	}				//JOptionPane mostra na tela

}			
