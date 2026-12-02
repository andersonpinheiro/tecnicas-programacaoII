package siga;

import java.util.List;

/**
 * Camada de serviço responsável por centralizar as regras de domínio e orquestrar
 * as operações CRUD de {@link Aluno} sobre a abstração {@link AlunoDAO}.
 *
 * <p>Toda validação acadêmica (obrigatoriedade de nome, obrigatoriedade de matrícula
 * e faixa válida de média em {@code [0.0, 10.0]}) reside exclusivamente nesta classe,
 * evitando divergências com a camada de apresentação.</p>
 */
public class ServicoAluno {

    private final AlunoDAO dao;

    /**
     * Cria o serviço injetando o repositório de alunos (Inversão de Dependência — DIP).
     *
     * @param dao implementação de {@link AlunoDAO} usada para persistência; não pode ser nula
     * @throws IllegalArgumentException se {@code dao} for {@code null}
     */
    public ServicoAluno(AlunoDAO dao) {
        if (dao == null) {
            throw new IllegalArgumentException("O AlunoDAO é obrigatório.");
        }
        this.dao = dao;
    }

    /**
     * Valida os dados acadêmicos e cadastra um novo aluno.
     *
     * @param aluno aluno a cadastrar; deve possuir nome não vazio, matrícula não vazia
     *              e média no intervalo fechado {@code [0.0, 10.0]}
     * @throws IllegalArgumentException se {@code aluno} for {@code null}, se nome ou matrícula
     *                                  estiverem em branco ou se a média estiver fora de {@code [0.0, 10.0]}
     * @throws IllegalStateException se já existir aluno cadastrado com a mesma matrícula
     */
    public void cadastrar(Aluno aluno) {
        validar(aluno);
        dao.inserir(aluno);
    }

    /**
     * Devolve a relação atual de alunos cadastrados.
     *
     * @return cópia defensiva da lista de alunos mantida pelo DAO (nunca {@code null})
     */
    public List<Aluno> listar() {
        return dao.listarTodos();
    }

    /**
     * Consulta um aluno específico pela matrícula, exigindo que o registro exista.
     *
     * @param matricula código da matrícula a consultar; não pode ser nulo nem em branco
     * @return o {@link Aluno} correspondente (nunca {@code null})
     * @throws IllegalArgumentException se {@code matricula} estiver em branco ou não existir na base
     */
    public Aluno consultar(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Matrícula é obrigatória para consulta.");
        }
        Aluno aluno = dao.buscarPorMatricula(matricula);
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não encontrado na base de dados.");
        }
        return aluno;
    }

    /**
     * Valida novamente todas as regras de domínio e atualiza um aluno já cadastrado.
     *
     * @param aluno registro atualizado com matrícula existente, nome não vazio
     *              e média no intervalo fechado {@code [0.0, 10.0]}
     * @throws IllegalArgumentException se os dados forem inválidos ou se a matrícula não existir na base
     */
    public void alterar(Aluno aluno) {
        validar(aluno);
        dao.atualizar(aluno);
    }

    /**
     * Remove um aluno existente a partir de sua matrícula.
     *
     * @param matricula código da matrícula a excluir; não pode ser nulo nem em branco
     * @throws IllegalArgumentException se {@code matricula} estiver em branco ou não existir na base
     */
    public void excluir(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("Matrícula é obrigatória para exclusão.");
        }
        dao.remover(matricula);
    }

    private void validar(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo.");
        }
        if (aluno.getNome() == null || aluno.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
        if (aluno.getMatricula() == null || aluno.getMatricula().isBlank()) {
            throw new IllegalArgumentException("Matrícula é obrigatória.");
        }
        if (aluno.getMedia() < 0 || aluno.getMedia() > 10) {
            throw new IllegalArgumentException("Média deve estar entre 0 e 10.");
        }
    }
}
