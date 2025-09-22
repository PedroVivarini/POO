package exemplos;

public class Campeonato {
	private int id;
	private String time;
	private int pontos;
	private static int contadorTimes=0;
	
	//static é uma váreavel compartilhada entre todos  
	
	//construtor não tem retorno e não é void
	//contrutor é uma caracteris da classe (tem que ter o mesmo nome)
	//construtor vazio (default)
//	public Campeonato() {
//		System.out.println("construtor executado!");
//	}
	
	//Overload - mesmo nome com argumentos diferentes 
	//contrutor cheio
	public Campeonato (int codigo, String time, int pontos) {
		this.id = id;
		this.time = time;
		this.pontos = pontos;
		contadorTimes++;	
	}
	
	
	public static int getContadorTimes() {
		return contadorTimes;
	}

	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public int getPontos() {
		return pontos;
	}
	public void setPontos(int pontos) {
		this.pontos = pontos;
	}
	
	
	
}
