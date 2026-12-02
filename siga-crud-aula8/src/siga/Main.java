package siga;

import java.util.List;

/**
 * Camada de apresentação em console do SIGA (Aula 8 — CRUD completo e Etapa 1).
 *
 * <p>Delega todas as operações e regras de domínio para {@link ServicoAluno},
 * limitando-se a acionar os fluxos de demonstração e traduzir exceções em
 * mensagens compreensíveis ao usuário.</p>
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - CRUD Completo e Camada de Serviço (Refatorado) ===\n");

        AlunoDAO dao = new AlunoDAOMemoria();
        ServicoAluno servico = new ServicoAluno(dao);

        // --- CREATE ---
        cadastrar(servico, new Aluno("Maria Silva", "2026001", 8.5));
        cadastrar(servico, new Aluno("João Souza",  "2026002", 6.0));
        System.out.println();

        // --- READ ---
        System.out.println("Alunos cadastrados:");
        for (Aluno aluno : servico.listar()) {
            System.out.println("  " + aluno);
        }

        // Cópia defensiva: mutações na lista retornada não afetam o DAO.
        List<Aluno> lista = servico.listar();
        lista.add(new Aluno("Intruso Silva", "9999999", 10));
        System.out.println("\nApós a tela inserir um aluno DIRETAMENTE na lista retornada:");
        for (Aluno aluno : servico.listar()) {
            System.out.println("  " + aluno);
        }
        System.out.println("  (o 'Intruso' NÃO entrou no sistema, graças à cópia defensiva)");

        // Exclusão com verificação de existência.
        System.out.println("\nExclusão de matrícula inexistente:");
        try {
            servico.excluir("0000000");
        } catch (IllegalArgumentException e) {
            System.out.println("  Serviço recusou exclusão: " + e.getMessage());
        }

        // Validação centralizada no serviço (média permitida apenas entre 0 e 10).
        Aluno suspeito = new Aluno("Média Absurda", "2026003", 50);
        System.out.println("\nTentativa de cadastrar aluno com média 50:");
        try {
            servico.cadastrar(suspeito);
        } catch (IllegalArgumentException e) {
            System.out.println("  Serviço recusou cadastro: " + e.getMessage());
        }

        // --- READ (um) ---
        System.out.println("\nBusca por matrícula existente:");
        try {
            Aluno consultado = servico.consultar("2026001");
            System.out.println("  Encontrado: " + consultado);
        } catch (IllegalArgumentException e) {
            System.out.println("  Erro: " + e.getMessage());
        }

        // --- UPDATE ---
        System.out.println("\nAtualização de aluno existente (mudando média para 9.0):");
        try {
            servico.alterar(new Aluno("Maria Silva", "2026001", 9.0));
            System.out.println("  Atualizado com sucesso. Nova situação:");
            System.out.println("  " + servico.consultar("2026001"));
        } catch (IllegalArgumentException e) {
            System.out.println("  Erro ao atualizar: " + e.getMessage());
        }

        System.out.println("\n=== Atividade Concluída ===");
    }

    private static void cadastrar(ServicoAluno servico, Aluno aluno) {
        try {
            servico.cadastrar(aluno);
            System.out.println("Cadastrado: " + aluno);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Não foi possível cadastrar: " + e.getMessage());
        }
    }
}
