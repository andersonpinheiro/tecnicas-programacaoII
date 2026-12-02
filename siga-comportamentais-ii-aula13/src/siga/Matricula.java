package siga;

/**
 * Contexto (Context) do padrão State (Etapas 4 e 5).
 *
 * Delega todas as transições do ciclo de vida ao objeto EstadoMatricula atual.
 * Os métodos públicos de transição contêm apenas uma linha cada, sem nenhum if.
 */
public class Matricula {

    private final Aluno aluno;
    private final String codigoTurma;
    private EstadoMatricula estado = new PreMatriculada();

    public Matricula(Aluno aluno, String codigoTurma) {
        this.aluno = aluno;
        this.codigoTurma = codigoTurma;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public String getCodigoTurma() {
        return codigoTurma;
    }

    public String getSituacao() {
        return estado.getDescricao();
    }

    void mudarPara(EstadoMatricula novoEstado) {
        this.estado = novoEstado;
    }

    public void confirmar() {
        estado.confirmar(this);
    }

    public void trancar() {
        estado.trancar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    public void concluir() {
        estado.concluir(this);
    }
}
