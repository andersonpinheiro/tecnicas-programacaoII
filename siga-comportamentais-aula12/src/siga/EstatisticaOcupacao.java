package siga;

import java.util.HashMap;
import java.util.Map;

/**
 * Quinta reação (Etapa 5): observador concreto que contabiliza a estatística
 * de ocupação por turma/curso a cada nova matrícula, adicionado sem alterar
 * uma única linha da FachadaMatricula.
 */
public class EstatisticaOcupacao implements OuvinteMatricula {

    private final Map<String, Integer> matriculasPorTurma = new HashMap<>();

    @Override
    public void aoMatricular(Matricula matricula) {
        String turma = matricula.getCodigoTurma();
        int total = matriculasPorTurma.getOrDefault(turma, 0) + 1;
        matriculasPorTurma.put(turma, total);
        System.out.println("   [estatistica] ocupacao atualizada de " + turma
                + ": " + total + " aluno(s) matriculado(s)");
    }
}

