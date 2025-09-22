package exercicioaula7;

import java.io.ObjectInputStream.GetField;
import java.time.LocalDate;

public class TesteOficina {

	public static void main(String[] args) {
		
		Propietario dono = new Propietario("Pedro");
		Carro car1 = new Carro("Siena", 200, LocalDate.of(2025, 9, 13), dono ,"Carro");
		
		System.out.println("Nome: " + car1.propietario);
		System.out.println("==================================");
		System.out.println("Dados do Veiculo:\n"+ car1.toString());
		System.out.println("===================================");
		System.out.println("Valor Cobrado: "+car1.valorCobrado);
		System.out.println("Valor troca óleo: "+ car1.trocarOleo());
		System.out.println("Valor Revisão: "+ car1.revisao());
	}

}
