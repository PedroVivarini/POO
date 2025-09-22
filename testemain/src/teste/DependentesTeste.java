
package teste;

import java.time.LocalDate;
import java.time.Period;



public class DependentesTeste extends PessoaTeste {
    private ParentescoTeste parentesco;

    public DependentesTeste(String nome, String cpf, LocalDate dataNascimento, ParentescoTeste parentesco) throws ExcepitionTeste {
        super(nome, cpf, dataNascimento);
        if (Period.between(dataNascimento, LocalDate.now()).getYears() >= 18) {
            throw new ExcepitionTeste("Dependente deve ter menos de 18 anos.");
        }
        this.parentesco = parentesco;
    }

    public ParentescoTeste getParentesco() {
        return parentesco;
    }
}