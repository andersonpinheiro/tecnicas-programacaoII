package siga;

/**
 * Quinto estado concreto (Etapa 5): Concluida.
 * Estado terminal alcançável a partir de Confirmada, sem permitir novas
 * transições de confirmação, trancamento ou cancelamento.
 */
public class Concluida implements EstadoMatricula {

    @Override
    public void confirmar(Matricula matricula) {
        throw new IllegalStateException(
                "Nao e possivel confirmar uma matricula " + getDescricao());
    }

    @Override
    public void trancar(Matricula matricula) {
        throw new IllegalStateException(
                "Nao e possivel trancar uma matricula " + getDescricao());
    }

    @Override
    public void cancelar(Matricula matricula) {
        throw new IllegalStateException(
                "Nao e possivel cancelar uma matricula " + getDescricao());
    }

    @Override
    public void concluir(Matricula matricula) {
        throw new IllegalStateException(
                "Nao e possivel concluir uma matricula " + getDescricao());
    }

    @Override
    public String getDescricao() {
        return "CONCLUIDA";
    }
}

