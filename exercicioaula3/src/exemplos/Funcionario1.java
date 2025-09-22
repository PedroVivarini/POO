package exemplos;

public class Funcionario1 {
		private String nome;
		private double salario;
		
		
		
		public Funcionario1(String nome, double salario) {
			this.nome = nome;
			this.salario = salario;
		}
		
		public double CalcularInss() {
			return salario * 0.06;
		}
		
		public double CalcularValeTrasporte() {
			return salario * 0.11;
		}
		public double CalcularSalario() {
			return salario - CalcularInss() - CalcularValeTrasporte();
		}
		
		public String getNome() {
			return nome;
		}
		public void setNome(String nome) {
			this.nome = nome;
		}
		public double getSalario() {
			return salario;
		}
		public void setSalario(double salario) {
			this.salario = salario;
		}
		
}
