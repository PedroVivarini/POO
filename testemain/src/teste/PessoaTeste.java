
package teste;

import java.time.LocalDate;

public abstract class PessoaTeste {
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;

    public PessoaTeste(String nome, String cpf, LocalDate dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }
}