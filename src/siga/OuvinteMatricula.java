package siga;

/**
 * Padrão Observer (Observer): contrato para qualquer componente interessado em
 * reagir ao fato consumado de uma nova matrícula realizada.
 */
public interface OuvinteMatricula {

    void aoMatricular(Matricula matricula);
}

