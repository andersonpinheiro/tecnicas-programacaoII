package siga;

public class DescontoSemDesconto implements Desconto {
    @Override
    public double aplicar(double valorBase) {
        return valorBase;
    }
}