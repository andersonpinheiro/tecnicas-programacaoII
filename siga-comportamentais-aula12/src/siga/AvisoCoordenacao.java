package siga;

/**
 * Observador concreto (ConcreteObserver) que avisa a coordenação.
 * Simula uma falha proposital de serviço indisponível para comprovar o
 * isolamento de falhas no PublicadorMatricula (Etapa 4).
 */
public class AvisoCoordenacao implements OuvinteMatricula {

    @Override
    public void aoMatricular(Matricula matricula) {
        enviar(matricula.getCodigoTurma());
    }

    public void enviar(String codigoTurma) {
        throw new IllegalStateException(
                "servico de aviso indisponivel para " + codigoTurma);
    }
}
