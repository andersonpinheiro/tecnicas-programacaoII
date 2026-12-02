package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Padrão Adapter (Adapter): adapta o componente externo {@link SecretariaLegadoWS}
 * para a interface esperada pelo domínio ({@link FonteDeAlunos}).
 *
 * <p>Centraliza a conversão de {@code String[][]} para {@code List<Aluno>} e aplica
 * a normalização de situação ({@code "A"}/{@code "a"}) em um único ponto do sistema.</p>
 */
public class AdaptadorSecretariaLegado implements FonteDeAlunos {

    private final SecretariaLegadoWS servicoLegado;

    /**
     * Cria o adaptador envolvendo o serviço legado por composição.
     *
     * @param servicoLegado instância do serviço externo da secretaria; não deve ser nula
     */
    public AdaptadorSecretariaLegado(SecretariaLegadoWS servicoLegado) {
        this.servicoLegado = servicoLegado;
    }

    @Override
    public List<Aluno> buscarTodos() {
        List<Aluno> alunos = new ArrayList<>();
        for (String[] linha : servicoLegado.consultarTabelaAlunos()) {
            Aluno aluno = new Aluno(linha[0], linha[1]);
            aluno.setAtivo("A".equalsIgnoreCase(linha[2]));
            alunos.add(aluno);
        }
        return alunos;
    }
}
