package siga;

import java.util.List;

/**
 * Contrato de acesso a dados de {@link Aluno} contemplando as quatro operações
 * completas de CRUD (Create, Read, Update e Delete) na linguagem do domínio.
 */
public interface AlunoDAO {

    /**
     * Insere um novo aluno garantindo unicidade da matrícula.
     *
     * @param aluno aluno validado a ser armazenado; não deve ser nulo
     * @throws IllegalStateException se já existir outro aluno cadastrado com a mesma matrícula
     */
    void inserir(Aluno aluno);

    /**
     * Pesquisa um aluno pela chave exata da sua matrícula.
     *
     * @param matricula código identificador do aluno
     * @return o {@link Aluno} encontrado, ou {@code null} quando não houver correspondência
     */
    Aluno buscarPorMatricula(String matricula);

    /**
     * Lista todos os alunos cadastrados de forma segura contra mutações externas.
     *
     * <p>As implementações devem devolver uma <strong>cópia defensiva</strong> da coleção
     * interna: adicionar ou remover elementos da lista retornada não pode alterar o estado
     * armazenado no DAO.</p>
     *
     * @return nova lista contendo os alunos armazenados (vazia se não houver registros; nunca {@code null})
     */
    List<Aluno> listarTodos();

    /**
     * Atualiza o registro de um aluno já cadastrado, identificado pela mesma matrícula.
     *
     * @param aluno instância contendo os novos dados do aluno
     * @throws IllegalArgumentException se não existir aluno cadastrado com a matrícula informada
     */
    void atualizar(Aluno aluno);

    /**
     * Remove o aluno correspondente à matrícula informada, falhando explicitamente se inexistente.
     *
     * @param matricula código da matrícula a excluir
     * @throws IllegalArgumentException se nenhuma matrícula correspondente for encontrada
     */
    void remover(String matricula);
}
