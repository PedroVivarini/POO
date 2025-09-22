
package classes;

import java.time.LocalDate;
import java.time.Period;

import Exception.DepedenteException;
import enums.Parentesco;

public class Dependente extends Pessoa {
    private Parentesco parentesco;

    public Dependente(String nome, String cpf, LocalDate dataNascimento, Parentesco parentesco) throws DepedenteException {
        super(nome, cpf, dataNascimento);
        if (Period.between(dataNascimento, LocalDate.now()).getYears() >= 18) {
            throw new DepedenteException("Dependente deve ter menos de 18 anos.");
        }
        this.parentesco = parentesco;
    }

    public Parentesco getParentesco() {
        return parentesco;
    }
}