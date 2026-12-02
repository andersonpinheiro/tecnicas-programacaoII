package siga;

/**
 * Componente (Component) do padrão Composite para a estrutura curricular hierárquica.
 *
 * <p>Unifica folhas ({@link Disciplina}) e compostos ({@link Modulo}) sob um contrato
 * polimórfico, eliminando verificações de tipo com {@code instanceof}.</p>
 */
public interface ItemCurricular {

    /**
     * Obtém o título descritivo do item curricular (nome da disciplina ou do módulo).
     *
     * @return nome legível do item curricular
     */
    String getNome();

    /**
     * Calcula a carga horária total do item em horas inteiras.
     *
     * <p>Em folhas devolve a própria carga horária; em compostos devolve a soma
     * recursiva da carga horária de todos os subitens contidos em qualquer profundidade.</p>
     *
     * @return carga horária total em horas ({@code >= 0})
     */
    int getCargaHoraria();

    /**
     * Imprime a representação hierárquica do item na saída padrão.
     *
     * @param nivel profundidade de recuo na árvore ({@code >= 0}); cada unidade acrescenta dois espaços à esquerda
     */
    void imprimir(int nivel);
}
