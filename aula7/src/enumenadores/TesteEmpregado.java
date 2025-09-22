package enumenadores;

import enumenadores.Empregado.EstadoCivil;

public class TesteEmpregado {

	public static void main(String[] args) {
		Empregado empregado = new Empregado("João", "j@gmail.com",EstadoCivil.SOLTEIRO, Setor.FINANCEIRO);
	}

}
