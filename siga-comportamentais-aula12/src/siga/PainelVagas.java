package siga;

/**
 * Observador concreto (ConcreteObserver) que atualiza o painel de vagas
 * sempre que uma matrícula é publicada.
 */
public class PainelVagas implements OuvinteMatricula {

    @Override
    public void aoMatricular(Matricula matricula) {
        atualizar(matricula.getCodigoTurma());
    }

    public void atualizar(String codigoTurma) {
        System.out.println("   [painel] vagas de " + codigoTurma + " atualizadas");
    }
}
