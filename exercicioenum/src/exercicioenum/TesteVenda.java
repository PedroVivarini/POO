package exercicioenum;

import java.time.LocalDate;

public class TesteVenda {

	public static void main(String[] args) {
		Produto produto1 = new Produto(123, "TV", 2000., Categoria.ELETRONICO);
		Produto produto2 = new Produto(143, "Pneu", 300., Categoria.AUTOMITIVO);
		Produto produto3 = new Produto(156, "Celular", 3500., Categoria.ELETRONICO);
		
		
		Venda venda1 = new Venda(produto1, LocalDate.of(2025, 9, 12), 1, 2000.);
		Venda venda2 = new Venda(produto2, LocalDate.of(2025, 9, 12), 4, 300.);
		Venda venda3 = new Venda(produto3, LocalDate.of(2025, 9, 12), 1, 3500.);
		
		produto1.getDescricao();
		produto2.getDescricao();
		produto3.getDescricao();
		
		produto1.getValor();
		produto2.getValor();
		produto3.getValor();
		
		
		double totalVenda = venda1.getTotalVenda() + venda2.getTotalVenda() + venda3.getTotalVenda();
		
		
		
		
		System.out.println("Total por Item:");
		System.out.println("=============================");
		System.out.println(produto1.getDescricao()+" - "+venda1.getTotalVenda());
		System.out.println(produto2.getDescricao()+" - "+venda2.getTotalVenda());
		System.out.println(produto3.getDescricao()+" - "+venda3.getTotalVenda());
		System.out.println("==============================");
		System.out.println("Total geeral: " + totalVenda);
		
	}

}
