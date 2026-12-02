package siga;

/**
 * Estratégia concreta (ConcreteStrategy) que aplica 10% de desconto para egressos.
 * O percentual existe em um único ponto do sistema.
 */
public class DescontoEgresso implements PoliticaDesconto {

    private static final double FATOR_PAGAMENTO = 0.90;

    @Override
    public double aplicar(double valorBase) {
        return valorBase * FATOR_PAGAMENTO;
    }

    @Override
    public String getDescricao() {
        return "Desconto egresso (10%)";
    }
}

