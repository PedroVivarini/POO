package exemplos;

public class Conta {
	//Atributos
	int numero;
	String titular;
	double saldo;		// double = real
	
	
	//COMPORTAMENTOS DA CLASSE - MÉTODOS
	
	//método sem retorno
	public void deposito(double valor) {
		saldo +=  valor;		// ou saldo = saldo + valor
		System.out.println("Depósito efetuado com sucesso!");
		
	}
	//método com retorno
	
	public boolean saque (double valor) {
		if (saldo >= valor) {		//valor no caso é quanto o cliente que sacar
									//se o valor for maior doq o saldo dele retorna false
			saldo -= valor;			
			//System.out.println("Saque efetuado!");
			return true;
		}else{
			//System.out.println("Saque não efetuado");
			return false;
		}
	}
}
