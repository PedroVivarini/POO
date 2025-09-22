package classes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import Exception.DepedenteException;
import enums.EnumImpostoDeRenda;

public class Funcionario extends Pessoa {
    private double salarioBruto;
    private final List<Dependente> dependentes = new ArrayList<>();

    public Funcionario(String nome, String cpf, LocalDate dataNascimento, double salarioBruto) {
        super(nome, cpf, dataNascimento);
        this.salarioBruto = salarioBruto;
    }

    public void adicionarDependente(Dependente d) throws DepedenteException {
        boolean cpfJaExiste = dependentes.stream().anyMatch(dep -> dep.getCpf().equals(d.getCpf()));
        if (cpfJaExiste) {
            throw new DepedenteException("CPF de dependente duplicado: " + d.getCpf());
        }
        dependentes.add(d);
    }

    public double getSalarioBruto() {
        return salarioBruto;
    }

    public void setSalarioBruto(double salarioBruto) {
        this.salarioBruto = salarioBruto;
    }

    public List<Dependente> getDependentes() {
        return dependentes;
    }

   
}