package conexao;

import persistence.ClienteDao;

public class TesteLista {

	public static void main(String[] args) {

		ClienteDao dao = new ClienteDao();
		
		
		System.out.println(dao.listar());
		
		
		
	}

}
