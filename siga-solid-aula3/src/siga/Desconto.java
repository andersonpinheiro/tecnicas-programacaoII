package siga;

/**
 * Contrato para cálculo de políticas de desconto sobre a mensalidade escolar (OCP).
 *
 * <p>Cada implementação encapsula uma regra percentual distinta, permitindo
 * estender os descontos do SIGA sem modificar {@link Matricula}.</p>
 */
public interface Desconto {

    /**
     * Calcula o valor final da mensalidade após a aplicação do desconto.
     *
     * @param valorBase valor bruto da mensalidade em reais (R$), esperado não negativo ({@code >= 0.0})
     * @return valor líquido a pagar em reais (R$), menor ou igual a {@code valorBase}
     */
    double aplicar(double valorBase);
}
