package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Padrão Adapter (Adapter): adapta o componente incompatível (SecretariaLegadoWS)
 * para o formato esperado pelo domínio (FonteDeAlunos).
 * Centraliza a conversão de String[][] para List<Aluno> e resolve
 * a regra de formatação (equalsIgnoreCase) em um único lugar.
 */
public class AdaptadorSecretariaLegado implements FonteDeAlunos {

    private final SecretariaLegadoWS servicoLegado;

    // Recebe o objeto legado via Composição
    public AdaptadorSecretariaLegado(SecretariaLegadoWS servicoLegado) {
        this.servicoLegado = servicoLegado;
    }

    @Override
    public List<Aluno> buscarTodos() {
        List<Aluno> alunos = new ArrayList<>();
        // Faz a chamada ao legado e converte os dados centralizadamente
        for (String[] linha : servicoLegado.consultarTabelaAlunos()) {
            Aluno aluno = new Aluno(linha[0], linha[1]);
            // Correção da divergência centralizada aqui (equalsIgnoreCase)
            aluno.setAtivo("A".equalsIgnoreCase(linha[2]));
            alunos.add(aluno);
        }
        return alunos;
    }
}
