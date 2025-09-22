package revisao;

public class Testeplano {

	public static void main(String[] args) {
		Clinica clinica = new Clinica("Amil", 80, 5, "Ckeckup", "123");
		Anestesista anestesista = new Anestesista("Amil", 80, 5, "Jose", 123, "Geral");
		Pediatra pediatra = new Pediatra("Amil", 80, 5, "Joaquim", 132, false);
		ControlePgto pgto = new ControlePgto ();
		
		System.out.println("Valor Pago Clínica:" );
		pgto.calcularTotalPago(clinica);
		System.out.println("Valor pago clínica" + clinica.getValorPago());
		
		System.out.println("Valor pago Anestesista:" );
		pgto.calcularTotalPago(anestesista);
		System.out.println("Valor pago Anestesista" + anestesista.getValorPago());

		
		System.out.println("Valor pago Pediatra:"+pediatra.calcularPagamento() );
		pgto.calcularTotalPago(pediatra);
		System.out.println("Valor pago Pediatra");

		
		System.out.println(clinica.toString());
		System.out.println(anestesista.toString());
		System.out.println(pediatra.toString());
		System.out.println("Total Geral pago pela Amil:" + pgto.getTotalPago());
		
	}

}
