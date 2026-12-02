package siga;

/**
 * Estado concreto (ConcreteState): Trancada.
 * Permite reabrir (voltar para Confirmada) ou encerrar em definitivo (Cancelada).
 */
public class Trancada implements EstadoMatricula {

    @Override
    public void confirmar(Matricula matricula) {
        matricula.mudarPara(new Confirmada());
    }

    @Override
    public void trancar(Matricula matricula) {
        throw new IllegalStateException(
                "Nao e possivel trancar uma matricula " + getDescricao());
    }

    @Override
    public void cancelar(Matricula matricula) {
        matricula.mudarPara(new Cancelada());
    }

    @Override
    public void concluir(Matricula matricula) {
        throw new IllegalStateException(
                "Nao e possivel concluir uma matricula " + getDescricao());
    }

    @Override
    public String getDescricao() {
        return "TRANCADA";
    }
}

