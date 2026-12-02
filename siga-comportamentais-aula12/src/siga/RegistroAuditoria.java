package siga;

/**
 * Observador concreto (ConcreteObserver) que registra a operação de matrícula
 * no log de auditoria.
 */
public class RegistroAuditoria implements OuvinteMatricula {

    @Override
    public void aoMatricular(Matricula matricula) {
        registrar("MATRICULA", matricula.getAluno().getMatricula());
    }

    public void registrar(String operacao, String matriculaAluno) {
        System.out.println("   [auditoria] " + operacao + " - " + matriculaAluno);
    }
}
