package siga;

/**
 * Componente base (Component) do padrão Decorator para emissão de relatórios do SIGA.
 */
public interface Relatorio {

    /**
     * Gera o conteúdo textual completo do relatório, podendo incorporar
     * transformações aplicadas por decoradores empilhados em tempo de execução.
     *
     * @return texto formatado do relatório com linhas separadas por {@code '\n'} (nunca {@code null})
     */
    String gerar();
}
