package teste;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;



public class FuncionarioTeste extends PessoaTeste {
    private double salarioBruto;
    private final List<DependentesTeste> dependentes = new ArrayList<>();

    public FuncionarioTeste(String nome, String cpf, LocalDate dataNascimento, double salarioBruto) {
        super(nome, cpf, dataNascimento);
        this.salarioBruto = salarioBruto;
    }

    public void adicionarDependente(DependentesTeste d) throws ExcepitionTeste {
        boolean cpfJaExiste = dependentes.stream().anyMatch(dep -> dep.getCpf().equals(d.getCpf()));
        if (cpfJaExiste) {
            throw new ExcepitionTeste("CPF de dependente duplicado: " + d.getCpf());
        }
        dependentes.add(d);
    }

    public double getSalarioBruto() {
        return salarioBruto;
    }

    public void setSalarioBruto(double salarioBruto) {
        this.salarioBruto = salarioBruto;
    }

    public List<DependentesTeste> getDependentes() {
        return dependentes;
    }

    public double getDescontoInss() {
        double base = salarioBruto;
        double inss = base * 0.11;
        return Math.min(inss, 750.00);
    }

    public double getDescontoIr() {
        double base = salarioBruto - getDescontoInss();
        return base > 2500 ? (base - 2500) * 0.15 : 0.0;
    }

    public double getSalarioLiquido() {
        return salarioBruto - getDescontoInss() - getDescontoIr();
    }
}