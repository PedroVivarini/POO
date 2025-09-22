package arquivos;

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

import Exception.DepedenteException;
import classes.Dependente;
import classes.Funcionario;
import enums.Parentesco;
import metodos.CalcularFolha;

public class EntradaFun{

    private static final DateTimeFormatter DF = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void main(String[] args) {
        try {
            List<Funcionario> funcionarios = lerArquivoEntrada("C:/trabalhofinal/funcionario.csv");
            Set<Funcionario> conjuntoFuncionarios = new HashSet<>(funcionarios);
            escreverArquivoSaida(conjuntoFuncionarios, "C:/trabalhofinal/arquivosaida.csv");
            System.out.println("Processamento concluído com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao processar arquivos: " + e.getMessage());
        }
    }

    public static List<Funcionario> lerArquivoEntrada(String nomeArqEntrada) throws IOException {
        List<Funcionario> funcionarios = new ArrayList<>();
        Funcionario atual = null;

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
                    atual = new Funcionario(nome, cpf, LocalDate.parse(data, DF), Double.parseDouble(salario));
                } else {
                    String nomeDep = dados[0];	
                    String cpfDep = dados[1];
                    String dataDep = dados[2].trim();
                    String parentescoDep = dados[3];
                    
                    
                    try {
                        Parentesco parentesco = Parentesco.valueOf(parentescoDep.trim().toUpperCase());
                        Dependente dep = new Dependente(nomeDep, cpfDep, LocalDate.parse(dataDep, DF), parentesco);
                        atual.adicionarDependente(dep);
                    } catch (DepedenteException | IllegalArgumentException e) {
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

    public static void escreverArquivoSaida(Set<Funcionario> funcionarios, String nomeArqSaida) throws IOException {
    	 CalcularFolha calcularFolha = new CalcularFolha();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream(nomeArqSaida), StandardCharsets.UTF_8))) {
            for (Funcionario f : funcionarios) {
            	double inss = calcularFolha.calculoInss(f.getSalarioBruto());
            	double ir = calcularFolha.calculoImpostodeRenda(f, inss);
                String linha = String.join(";",
                        f.getNome(),
                        f.getCpf(),
                        String.format(Locale.US, "%.2f", inss),
                        String.format(Locale.US, "%.2f", ir ),
                        String.format(Locale.US, "%.2f", calcularFolha.calculoSalarioLiquido(f.getSalarioBruto(), inss, ir))
                );
                out.println(linha);
            }
        }
    }
}
