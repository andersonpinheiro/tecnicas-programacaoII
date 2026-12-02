package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Fachada de orquestração dos passos essenciais da matrícula, desacoplada das
 * reações pós-matrícula por meio de {@link PublicadorMatricula}.
 */
public class FachadaMatricula {

    private final List<Matricula> armazem = new ArrayList<>();
    private final PublicadorMatricula publicador;

    /**
     * Cria a fachada associando-a ao publicador responsável por disparar as reações.
     *
     * @param publicador publicador de eventos de matrícula; não pode ser nulo
     * @throws IllegalArgumentException se {@code publicador} for {@code null}
     */
    public FachadaMatricula(PublicadorMatricula publicador) {
        if (publicador == null) {
            throw new IllegalArgumentException("O publicador não pode ser nulo.");
        }
        this.publicador = publicador;
    }

    /**
     * Instancia e persiste uma nova matrícula em memória e publica o evento para os
     * observadores registrados no {@link PublicadorMatricula}.
     *
     * @param aluno aluno titular da matrícula
     * @param codigoTurma código identificador da turma (ex.: {@code "DSM-2A"})
     * @param politicaDesconto estratégia de desconto aplicada à matrícula; não pode ser nula
     * @return instância recém-criada e armazenada de {@link Matricula}
     * @throws IllegalArgumentException se {@code politicaDesconto} for {@code null}
     */
    public Matricula matricular(Aluno aluno, String codigoTurma, PoliticaDesconto politicaDesconto) {
        Matricula nova = new Matricula(aluno, codigoTurma, politicaDesconto);
        armazem.add(nova);
        publicador.publicar(nova);
        return nova;
    }

    /**
     * Retorna uma cópia defensiva de todas as matrículas armazenadas nesta fachada.
     *
     * @return nova lista com as matrículas efetuadas (nunca {@code null})
     */
    public List<Matricula> listar() {
        return new ArrayList<>(armazem);
    }
}
