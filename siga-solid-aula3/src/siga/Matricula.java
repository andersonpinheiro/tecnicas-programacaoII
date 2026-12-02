package siga;

/**
 * Classe Matricula refatorada respeitando OCP (via interface Desconto)
 * e DIP (via interface MatriculaRepositorio).
 */
public class Matricula {

    private Aluno aluno;
    private double valorBase;
    private Desconto desconto;
    private MatriculaRepositorio repositorio;

    // Injeção de dependências via construtor (DIP e OCP)
    public Matricula(Aluno aluno, double valorBase, Desconto desconto, MatriculaRepositorio repositorio) {
        this.aluno = aluno;
        this.valorBase = valorBase;
        this.desconto = (desconto != null) ? desconto : new DescontoSemDesconto();
        this.repositorio = repositorio;
    }

    // Aberto para novos descontos sem modificar este método (OCP)
    public double calcularMensalidade() {
        return desconto.aplicar(valorBase);
    }

    // Persistência delegada a uma abstração (DIP)
    public void salvar() {
        if (repositorio != null) {
            repositorio.gravar("Matrícula de " + aluno.getNome()
                    + " - mensalidade: " + calcularMensalidade());
        }
    }
}