package siga;

/**
 * Observador (Observer) para reações desacopladas ao evento de matrícula concluída.
 *
 * <p>Qualquer nova reação (e-mail, painel, auditoria, estatísticas) deve implementar
 * esta interface e ser registrada em {@link PublicadorMatricula}, sem modificar
 * {@link FachadaMatricula}.</p>
 */
public interface OuvinteMatricula {

    /**
     * Executa a reação específica do observador após a efetivação de uma matrícula.
     *
     * <p>Exceções não checadas ({@link RuntimeException}) lançadas por uma implementação
     * são capturadas e registradas isoladamente por {@link PublicadorMatricula#publicar(Matricula)},
     * sem interromper os demais observadores.</p>
     *
     * @param matricula matrícula recém-efetivada; nunca nula quando disparada pelo publicador
     */
    void aoMatricular(Matricula matricula);
}
