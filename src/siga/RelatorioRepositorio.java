package siga;

/**
 * Responsabilidade Única (SRP): Apenas PERSISTÊNCIA em arquivo/disco.
 */
public class RelatorioRepositorio {

    public void salvarEmArquivo(String conteudo, String caminho) {
        System.out.println("[disco] Gravando relatório em: " + caminho);
        System.out.println(conteudo);
    }
}