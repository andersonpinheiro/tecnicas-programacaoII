package siga;

import java.util.List;

/**
 * [COMENTÁRIO ESTRATÉGICO]
 * Padrão DAO (Data Access Object): esta interface abstrai 
 * todos os detalhes da persistência de dados.
 * O pulo do gato do DAO é que seus métodos "falam a língua do domínio" 
 * (ex: inserir, buscarPorMatricula) e não a língua do banco de dados 
 * (ex: insert, select, tabela).
 */
public interface AlunoDAO {
    void inserir(Aluno aluno);
    Aluno buscarPorMatricula(String matricula);
    List<Aluno> listarTodos();
    void atualizar(Aluno aluno);
    void remover(String matricula);
}
