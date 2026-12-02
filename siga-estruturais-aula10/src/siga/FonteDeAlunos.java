package siga;

import java.util.List;

/**
 * Interface alvo (Target) do padrão Adapter para leitura de alunos a partir de
 * fontes externas ou legadas.
 *
 * <p>Isola os clientes do SIGA (como {@link ImportadorAlunos} e {@link RelatorioSituacao})
 * do formato matricial bruto do sistema legado.</p>
 */
public interface FonteDeAlunos {

    /**
     * Obtém todos os alunos da fonte convertidos para entidades de domínio {@link Aluno}.
     *
     * <p>A situação cadastral deve vir normalizada independentemente de maiúsculas ou
     * minúsculas na origem (por exemplo, {@code "A"} e {@code "a"} indicam aluno ativo).</p>
     *
     * @return lista de alunos já convertidos e normalizados (vazia se não houver registros; nunca {@code null})
     */
    List<Aluno> buscarTodos();
}
