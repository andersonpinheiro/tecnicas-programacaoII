package siga;

/**
 * Interface que define o contrato para estratégias de desconto (OCP).
 */
public interface Desconto {
    double aplicar(double valorBase);
}