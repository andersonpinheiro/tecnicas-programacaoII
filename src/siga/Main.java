package siga;

/**
 * Ponto de entrada do SIGA (código INICIAL da atividade da Aula 7).
 *
 * O programa FUNCIONA: matricula alunos e gera o relatório. Mas repare na
 * saída: o ServicoMatricula está emitindo comandos SQL, ou seja, a regra de
 * negócio conhece a tecnologia de persistência. Sua tarefa é extrair essa
 * responsabilidade para um DAO.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade de Persistência e DAO (Solução) ===\n");

        System.out.println("--- Teste 1: Utilizando o Banco de Dados (AlunoDAOBancoSimulado) ---");
        AlunoDAO daoBanco = new AlunoDAOBancoSimulado();
        ServicoMatricula servicoComBanco = new ServicoMatricula(daoBanco);

        servicoComBanco.matricular(new Aluno("Maria Silva", "2026001", 8.5));
        servicoComBanco.matricular(new Aluno("João Souza",  "2026002", 6.0));
        System.out.println();
        servicoComBanco.gerarRelatorio();

        System.out.println("\n--- Teste 2: Utilizando Memória (AlunoDAOMemoria) ---");
        System.out.println("Nenhum SQL será executado, ideal para rodar os testes da regra de negócio.");
        
        AlunoDAO daoMemoria = new AlunoDAOMemoria();
        ServicoMatricula servicoComMemoria = new ServicoMatricula(daoMemoria);

        try {
            servicoComMemoria.matricular(new Aluno("Teste Inválido", "2026003", -1));
        } catch (IllegalArgumentException e) {
            System.out.println("Regra de negócio funcionou sem usar o banco de dados: " + e.getMessage());
        }
        
        servicoComMemoria.matricular(new Aluno("Aluno em Memória", "2026004", 10.0));
        System.out.println("\nGerando relatório apenas da memória:");
        servicoComMemoria.gerarRelatorio();
    }
}
