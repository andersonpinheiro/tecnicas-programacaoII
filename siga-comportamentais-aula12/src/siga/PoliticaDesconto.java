package siga;

/**
 * Padrão Strategy (Strategy): define o contrato para as políticas de cálculo
 * de desconto sobre o valor base da matrícula.
 */
public interface PoliticaDesconto {

    double aplicar(double valorBase);

    String getDescricao();
}

