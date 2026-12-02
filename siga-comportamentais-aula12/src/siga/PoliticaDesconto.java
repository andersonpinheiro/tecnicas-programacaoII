package siga;

/**
 * Estratégia (Strategy) para o cálculo de políticas de desconto sobre o valor
 * base da matrícula e do boleto.
 *
 * <p>Cada implementação encapsula um único percentual de desconto e não altera
 * o estado do contexto {@link Matricula}.</p>
 */
public interface PoliticaDesconto {

    /**
     * Aplica a regra de desconto sobre o valor bruto informado.
     *
     * @param valorBase valor original da mensalidade em reais (R$), esperado não negativo ({@code >= 0.0})
     * @return valor final em reais (R$) após a aplicação do percentual da política
     */
    double aplicar(double valorBase);

    /**
     * Descreve de forma legível o nome e o percentual da política aplicada.
     *
     * @return descrição textual usada em relatórios, boletos e logs (ex.: {@code "Desconto egresso (10%)"})
     */
    String getDescricao();
}
