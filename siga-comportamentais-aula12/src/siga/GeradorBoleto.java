package siga;

/**
 * Refatorado com o padrão Strategy (Etapa 3).
 * Em vez de manter uma segunda cadeia de condicionais divergente, delega o
 * cálculo diretamente para a mesma política de desconto associada à Matricula.
 */
public class GeradorBoleto {

    public double calcularValorDoBoleto(Matricula matricula, double valorBase) {
        return matricula.calcularValor(valorBase);
    }

    public void emitir(Matricula matricula, double valorBase) {
        double valor = calcularValorDoBoleto(matricula, valorBase);
        System.out.printf("   [boleto] %s (%s): R$ %.2f%n",
                matricula.getAluno().getNome(),
                matricula.getPoliticaDesconto().getDescricao(),
                valor);
    }
}
