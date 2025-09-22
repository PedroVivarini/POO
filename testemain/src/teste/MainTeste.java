package teste;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class MainTeste {

    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void main(String[] args) {
        try {
            List<FuncionarioTeste> funcionarios = lerArquivoEntrada("C:/trabalhofinal/funcionario.csv");
            Set<FuncionarioTeste> conjuntoFuncionarios = new HashSet<>(funcionarios);
            escreverArquivoSaida(conjuntoFuncionarios, "C:/trabalhofinal/arquivosaida.csv");
            System.out.println("Processamento concluído com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao processar arquivos: " + e.getMessage());
        }
    }

    public static List<FuncionarioTeste> lerArquivoEntrada(String nomeArqEntrada) throws IOException {
        List<FuncionarioTeste> funcionarios = new ArrayList<>();
        FuncionarioTeste atual = null;

        try (Scanner in = new Scanner(new InputStreamReader(new FileInputStream(nomeArqEntrada), StandardCharsets.UTF_8))) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                if (line == null) break;

                line = line.trim();
                if (line.isEmpty()) {
                    if (atual != null) {
                        funcionarios.add(atual);
                        atual = null;
                    }
                    continue;
                }

                String[] dados = line.split(";");
                for (int i = 0; i < dados.length; i++) {
                    dados[i] = dados[i].trim();
                }

                if (atual == null) {
                    String nome = dados[0];
                    String cpf = dados[1];
                    String data = dados[2].trim();
                    String salario = dados[3].replace(",", ".");
                    atual = new FuncionarioTeste(nome, cpf, LocalDate.parse(data, DF), Double.parseDouble(salario));
                } else {
                    String nomeDep = dados[0];
                    String cpfDep = dados[1];
                    String dataDep = dados[2].trim();
                    String parentescoDep = dados[3];
                    try {
                        ParentescoTeste parentesco = ParentescoTeste.valueOf(parentescoDep.trim().toUpperCase());
                        DependentesTeste dep = new DependentesTeste(nomeDep, cpfDep, LocalDate.parse(dataDep, DF), parentesco);
                        atual.adicionarDependente(dep);
                    } catch (ExcepitionTeste | IllegalArgumentException e) {
                        System.out.println("Dependente ignorado: " + e.getMessage());
                    }
                }
            }
        }

        if (atual != null) {
            funcionarios.add(atual);
        }
        return funcionarios;
    }

    public static void escreverArquivoSaida(Set<FuncionarioTeste> funcionarios, String nomeArqSaida) throws IOException {
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream(nomeArqSaida), StandardCharsets.UTF_8))) {
            for (FuncionarioTeste f : funcionarios) {
                String linha = String.join(";",
                        f.getNome(),
                        f.getCpf(),
                        String.format(Locale.US, "%.2f", f.getDescontoInss()),
                        String.format(Locale.US, "%.2f", f.getDescontoIr()),
                        String.format(Locale.US, "%.2f", f.getSalarioLiquido())
                );
                out.println(linha);
            }
        }
    }
}
