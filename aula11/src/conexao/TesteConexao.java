package conexao;

import java.sql.Connection;

public class TesteConexao {

	public static void main(String[] args) {

		Connection conection = new ConnectionFactory().getConnection();

	}

}
