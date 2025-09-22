package heranca;

public class Funcionario {
	private int id;
	private String nome;
	private String telefone;
	private String emial;
	private double salario;
	
	
	public Funcionario(int id, String nome, String telefone, String emial, double salario) {
		super();
		this.id = id;
		this.nome = nome;
		this.telefone = telefone;
		this.emial = emial;
		this.salario = salario;
	}
	
	
	@Override
	public String toString() {
		
		return "Nome;" + nome + "\ntelefone:" + telefone + "\nEmail:" + emial + "\nSalário:";
	}
	
	
	
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getEmial() {
		return emial;
	}
	public void setEmial(String emial) {
		this.emial = emial;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	public double calcularFolha() {
		return salario = salario - salario * 0.06;
		
	}
	
}
