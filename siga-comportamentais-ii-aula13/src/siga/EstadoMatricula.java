package siga;

/**
 * Contrato de estado (State) para o ciclo de vida de {@link Matricula}.
 *
 * <p>Diferentemente do padrão Strategy, os estados concretos conhecem as transições
 * permitidas a partir de si mesmos e alteram o estado interno do contexto por meio
 * de {@code matricula.mudarPara(...)}.</p>
 */
public interface EstadoMatricula {

    /**
     * Tenta transitar a matrícula para o estado {@link Confirmada}.
     *
     * @param matricula contexto cuja transição será executada
     * @throws IllegalStateException se a confirmação não for permitida a partir do estado atual
     */
    void confirmar(Matricula matricula);

    /**
     * Tenta transitar a matrícula para o estado {@link Trancada}.
     *
     * @param matricula contexto cuja transição será executada
     * @throws IllegalStateException se o trancamento não for permitido a partir do estado atual
     */
    void trancar(Matricula matricula);

    /**
     * Tenta transitar a matrícula para o estado terminal {@link Cancelada}.
     *
     * @param matricula contexto cuja transição será executada
     * @throws IllegalStateException se o cancelamento não for permitido a partir do estado atual
     */
    void cancelar(Matricula matricula);

    /**
     * Tenta transitar a matrícula para o estado terminal {@link Concluida}.
     *
     * @param matricula contexto cuja transição será executada
     * @throws IllegalStateException se a conclusão não for permitida a partir do estado atual
     */
    void concluir(Matricula matricula);

    /**
     * Retorna o rótulo canônico em maiúsculas que representa este estado.
     *
     * @return nome do estado (ex.: {@code "PRE_MATRICULADA"}, {@code "CONFIRMADA"}, {@code "CONCLUIDA"})
     */
    String getDescricao();
}
