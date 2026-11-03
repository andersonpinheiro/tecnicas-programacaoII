package siga;

/**
 * Contexto (Context) do padrão Strategy.
 * Recebe a estratégia PoliticaDesconto pronta por injeção de construtor e delega
 * o cálculo do valor, sem conter nenhuma estrutura condicional de decisão.
 */
public class Matricula {

    private final Aluno aluno;
    private final String codigoTurma;
    private final PoliticaDesconto politicaDesconto;

    public Matricula(Aluno aluno, String codigoTurma, PoliticaDesconto politicaDesconto) {
        if (politicaDesconto == null) {
            throw new IllegalArgumentException("A política de desconto não pode ser nula.");
        }
        this.aluno = aluno;
        this.codigoTurma = codigoTurma;
        this.politicaDesconto = politicaDesconto;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public String getCodigoTurma() {
        return codigoTurma;
    }

    public PoliticaDesconto getPoliticaDesconto() {
        return politicaDesconto;
    }

    public double calcularValor(double valorBase) {
        return politicaDesconto.aplicar(valorBase);
    }

    @Override
    public String toString() {
        return aluno.getNome() + " em " + codigoTurma + " [" + politicaDesconto.getDescricao() + "]";
    }
}
