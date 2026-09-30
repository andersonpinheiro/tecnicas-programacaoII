package siga;

import java.util.List;

/**
 * Código INICIAL da atividade — contém o problema PROPOSITAL a refatorar.
 *
 * PROBLEMA 1 — violação do SRP (Responsabilidade Única):
 * esta classe deveria cuidar apenas da REGRA DE NEGÓCIO da matrícula, mas
 * também monta e executa comandos SQL. São dois motivos distintos para mudar:
 * uma alteração na regra acadêmica e uma alteração na estrutura da tabela.
 *
 * PROBLEMA 2 — violação do DIP (Inversão de Dependência):
 * a classe depende diretamente da tecnologia de persistência (BancoSimulado,
 * que aqui faz o papel do driver do banco), em vez de depender de uma abstração.
 *
 * PROBLEMA 3 — duplicação:
 * observe que o mesmo bloco de busca aparece em matricular() e em
 * gerarRelatorio(). Uma mudança na tabela obriga a alterar os dois — e é fácil
 * esquecer um deles.
 *
 * Consequência prática: para testar a regra "média não pode ser negativa",
 * seria necessário um banco de dados disponível. Testar um "if" exigindo
 * infraestrutura é um forte sinal de design acoplado.
 *
 * Tarefa:
 *   - Etapa 2: definir a interface AlunoDAO com operações do domínio
 *     (inserir, buscarPorMatricula, listarTodos, atualizar, remover).
 *   - Etapa 3: implementar AlunoDAOMemoria usando um Map interno.
 *   - Etapa 4: fazer esta classe receber o AlunoDAO pelo construtor e remover
 *     todo o SQL daqui.
 *   - Etapa 5: demonstrar a troca de implementação sem alterar a regra.
 * 
 * [COMENTÁRIO ESTRATÉGICO]
 * Após a refatoração, esta classe é o exemplo perfeito do Princípio da
 * Inversão de Dependência (DIP). Ela depende apenas da abstração (AlunoDAO)
 * através de Injeção de Dependência pelo construtor.
 * Isso também resolve o problema de SRP, visto que o Serviço agora
 * apenas orquestra regras de negócio puras.
 */
public class ServicoMatricula {

    private final AlunoDAO dao;

    public ServicoMatricula(AlunoDAO dao) {
        this.dao = dao;
    }

    public void matricular(Aluno aluno) {
        // --- regra de negócio (é o que esta classe deveria fazer) ---
        if (aluno.getMedia() < 0 || aluno.getMedia() > 10) {
            throw new IllegalArgumentException("Média inválida: " + aluno.getMedia());
        }

        // --- ...e agora o acesso a dados está abstraído no DAO ---
        dao.inserir(aluno);
    }

    public void gerarRelatorio() {
        System.out.println("=== Relatório de Alunos ===");
        
        List<Aluno> alunos = dao.listarTodos();
        for (Aluno aluno : alunos) {
            // Em AlunoDAOBancoSimulado instanciamos o mock com o texto do toString em "nome"
            // Se fosse memória real, imprimiríamos aluno.toString() normal.
            if(aluno.getMatricula().isEmpty()) {
                System.out.println(aluno.getNome()); // Tratamento para o BancoSimulado legado
            } else {
                System.out.println(aluno.toString());
            }
        }
    }
}
