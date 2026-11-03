package siga;

/**
 * Estratégia concreta (ConcreteStrategy) que aplica 50% de desconto para bolsistas.
 * O percentual existe em um único ponto do sistema.
 */
public class DescontoBolsista implements PoliticaDesconto {

    private static final double FATOR_PAGAMENTO = 0.50;

    @Override
    public double aplicar(double valorBase) {
        return valorBase * FATOR_PAGAMENTO;
    }

    @Override
    public String getDescricao() {
        return "Desconto bolsista (50%)";
    }
}

