package siga;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Refatorado com SOLID ===\n");

        List<Aluno> alunos = Arrays.asList(
            new Aluno("Maria Silva", "2026001", "maria@exemplo.edu", 8.5, true),
            new Aluno("João Souza",  "2026002", "joao@exemplo.edu",  6.0, false),
            new Aluno("Ana Pereira", "2026003", "ana@exemplo.edu",   9.2, false)
        );

        // SRP aplicado: cada serviço cuida do seu domínio
        RelatorioFormatador formatador = new RelatorioFormatador();
        RelatorioRepositorio relatorioRepo = new RelatorioRepositorio();
        ServicoEmail emailService = new ServicoEmail();

        String conteudo = formatador.formatar(alunos);
        relatorioRepo.salvarEmArquivo(conteudo, "relatorios/alunos.txt");
        emailService.enviarPorEmail(conteudo, "coordenacao@exemplo.edu");

        System.out.println();

        // OCP e DIP aplicados: injeção de implementações concretas sob interfaces
        MatriculaRepositorio matriculaRepo = new GravadorMySQL();
        Desconto descontoBolsista = new DescontoBolsista();
        Desconto semDesconto = new DescontoSemDesconto();

        Matricula m1 = new Matricula(alunos.get(0), 1000.0, descontoBolsista, matriculaRepo);
        Matricula m2 = new Matricula(alunos.get(1), 1000.0, semDesconto, matriculaRepo);

        System.out.println("Mensalidade (bolsista): " + m1.calcularMensalidade());
        System.out.println("Mensalidade (sem desconto): " + m2.calcularMensalidade());

        m1.salvar();
        m2.salvar();
    }
}