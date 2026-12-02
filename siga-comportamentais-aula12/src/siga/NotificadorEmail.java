package siga;

/**
 * Observador concreto (ConcreteObserver) que envia confirmação por e-mail
 * sempre que uma matrícula é publicada.
 */
public class NotificadorEmail implements OuvinteMatricula {

    @Override
    public void aoMatricular(Matricula matricula) {
        enviarConfirmacao(matricula);
    }

    public void enviarConfirmacao(Matricula matricula) {
        System.out.println("   [e-mail] confirmacao para "
                + matricula.getAluno().getNome());
    }
}
