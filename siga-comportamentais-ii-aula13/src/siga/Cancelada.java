package siga;

/**
 * Estado concreto terminal (ConcreteState): Cancelada.
 * Nenhuma transição de saída é permitida.
 */
public class Cancelada implements EstadoMatricula {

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
        return "CANCELADA";
    }
}

