package siga;

/**
 * Estratégia concreta (ConcreteStrategy) que aplica 20% de desconto para servidores.
 * O percentual existe em um único ponto do sistema.
 */
public class DescontoServidor implements PoliticaDesconto {

    private static final double FATOR_PAGAMENTO = 0.80;

    @Override
    public double aplicar(double valorBase) {
        return valorBase * FATOR_PAGAMENTO;
    }

    @Override
    public String getDescricao() {
        return "Desconto servidor (20%)";
    }
}

