package siga;

/**
 * Representa a matrícula de um aluno com cálculo de mensalidade extensível (OCP)
 * e persistência desacoplada por inversão de dependência (DIP).
 */
public class Matricula {

    private final Aluno aluno;
    private final double valorBase;
    private final Desconto desconto;
    private final MatriculaRepositorio repositorio;

    /**
     * Cria uma matrícula associando aluno, valor base, política de desconto e repositório.
     *
     * @param aluno aluno titular da matrícula; não deve ser nulo
     * @param valorBase mensalidade bruta em reais (R$), esperada não negativa ({@code >= 0.0})
     * @param desconto estratégia de desconto a aplicar; se {@code null}, assume {@link DescontoSemDesconto}
     * @param repositorio mecanismo de persistência utilizado por {@link #salvar()}
     */
    public Matricula(Aluno aluno, double valorBase, Desconto desconto, MatriculaRepositorio repositorio) {
        this.aluno = aluno;
        this.valorBase = valorBase;
        this.desconto = (desconto != null) ? desconto : new DescontoSemDesconto();
        this.repositorio = repositorio;
    }

    /**
     * Calcula a mensalidade líquida delegando à estratégia de desconto injetada.
     *
     * @return valor final da mensalidade em reais (R$) após o desconto
     */
    public double calcularMensalidade() {
        return desconto.aplicar(valorBase);
    }

    /**
     * Persiste os dados consolidados da matrícula no repositório configurado.
     *
     * <p>Falha explicitamente caso nenhum repositório tenha sido fornecido no construtor,
     * evitando que a operação termine em silêncio sem gravar os dados.</p>
     *
     * @throws IllegalStateException se o repositório configurado for {@code null}
     */
    public void salvar() {
        if (repositorio == null) {
            throw new IllegalStateException("Nenhum repositório configurado para gravar a matrícula.");
        }
        repositorio.gravar("Matrícula de " + aluno.getNome()
                + " - mensalidade: " + calcularMensalidade());
    }
}
