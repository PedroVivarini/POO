package valendo10;

public class LojaPets {
	private String nomeLoja;
	private String animais [];
	
	
	public LojaPets(String nomeLoja, String[] animais) {
		super();
		this.nomeLoja = nomeLoja;
		this.animais = animais;
	}
	
	

	public String getNomeLoja() {
		return nomeLoja;
	}



	public void setNomeLoja(String nomeLoja) {
		this.nomeLoja = nomeLoja;
	}



	public String[] getAnimais() {
		return animais;
	}



	public void setAnimais(String[] animais) {
		this.animais = animais;
	}



	public void animal (Animal animal) {
	}
	
	public void listarAnimais () {
		
	}
	public void adotarAnimais(int index) {
		
	}
}
