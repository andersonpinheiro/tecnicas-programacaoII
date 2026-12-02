package siga;

/**
 * Abstração de persistência para registros de matrícula (DIP).
 *
 * <p>Permite que {@link Matricula} delegue a gravação sem depender de um
 * mecanismo concreto de armazenamento (como MySQL, PostgreSQL ou memória).</p>
 */
public interface MatriculaRepositorio {

    /**
     * Persiste a representação textual dos dados de uma matrícula.
     *
     * @param dados resumo formatado da matrícula a gravar; não deve ser nulo nem em branco
     */
    void gravar(String dados);
}
