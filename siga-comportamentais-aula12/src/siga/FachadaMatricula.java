package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Refatorada com o padrão Observer (Etapa 4).
 *
 * A fachada preserva seu papel legítimo de orquestrar os PASSOS da matrícula
 * (instanciar e gravar no armazém), mas não conhece mais nenhuma reação
 * concreta. Ao concluir a gravação, apenas publica o evento no
 * PublicadorMatricula, ficando fechada para modificação e aberta para novas
 * reações (Princípio Aberto/Fechado — OCP).
 */
public class FachadaMatricula {

    private final List<Matricula> armazem = new ArrayList<>();
    private final PublicadorMatricula publicador;

    public FachadaMatricula(PublicadorMatricula publicador) {
        if (publicador == null) {
            throw new IllegalArgumentException("O publicador não pode ser nulo.");
        }
        this.publicador = publicador;
    }

    public Matricula matricular(Aluno aluno, String codigoTurma, PoliticaDesconto politicaDesconto) {
        Matricula nova = new Matricula(aluno, codigoTurma, politicaDesconto);
        armazem.add(nova);
        publicador.publicar(nova);
        return nova;
    }

    public List<Matricula> listar() {
        return new ArrayList<>(armazem);
    }
}
