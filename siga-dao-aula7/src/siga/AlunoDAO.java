package siga;

import java.util.List;

/**
 * Contrato de acesso a dados para a entidade {@link Aluno} (padrão DAO).
 *
 * <p>Todos os métodos são expressos na linguagem do domínio acadêmico, isolando
 * os serviços de negócio de detalhes de SQL, tabelas ou mecanismo de armazenamento.</p>
 */
public interface AlunoDAO {

    /**
     * Armazena um novo aluno no repositório.
     *
     * @param aluno instância de aluno a persistir; não deve ser nula e deve possuir matrícula válida
     */
    void inserir(Aluno aluno);

    /**
     * Localiza um aluno pela sua matrícula institucional.
     *
     * @param matricula identificador único do aluno a pesquisar
     * @return o {@link Aluno} correspondente, ou {@code null} caso a matrícula não exista no repositório
     */
    Aluno buscarPorMatricula(String matricula);

    /**
     * Retorna todos os alunos atualmente armazenados.
     *
     * @return lista contendo os alunos cadastrados (vazia se não houver registros; nunca {@code null})
     */
    List<Aluno> listarTodos();

    /**
     * Substitui os dados de um aluno já existente com a mesma matrícula.
     *
     * @param aluno registro atualizado cuja matrícula identifica o aluno alvo
     */
    void atualizar(Aluno aluno);

    /**
     * Remove do repositório o aluno identificado pela matrícula informada.
     *
     * @param matricula identificador do aluno a ser excluído
     */
    void remover(String matricula);
}
