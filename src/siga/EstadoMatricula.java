package siga;

/**
 * Padrão State (State): contrato para cada fase do ciclo de vida da matrícula.
 * Cada estado concreto implementa apenas as transições válidas a partir de si
 * mesmo e rejeita as inválidas.
 */
public interface EstadoMatricula {

    void confirmar(Matricula matricula);

    void trancar(Matricula matricula);

    void cancelar(Matricula matricula);

    void concluir(Matricula matricula);

    String getDescricao();
}

