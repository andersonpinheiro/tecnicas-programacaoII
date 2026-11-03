package siga;

/**
 * Demonstra a aplicação dos padrões comportamentais Template Method e State (Aula 13).
 *
 * - Template Method: esqueleto de emissão final em DocumentoAcademico, garantindo
 *   que validação sempre ocorra antes do registro no log e que cabeçalho/rodapé
 *   existam em um único lugar, com gancho exigeAssinatura() para AtestadoFrequencia.
 * - State: cada fase do ciclo de vida da matrícula é representada por uma classe
 *   (PreMatriculada, Confirmada, Trancada, Cancelada e Concluida), com transições
 *   executadas pelos próprios estados sem condicionais em Matricula.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Aula 13: Template Method e State (Refatorado) ===");

        Aluno regular = new Aluno("2024001", "Maria Silva");
        regular.setCargaCumprida(560);

        Aluno irregular = new Aluno("2024002", "Joao Souza");
        irregular.setRegular(false);

        System.out.println();
        System.out.println("1) Emissao de documentos via Template Method (Etapas 2 e 3)");
        System.out.println(recuar(new HistoricoEscolar().emitir(regular)));
        System.out.println();
        System.out.println(recuar(new DeclaracaoVinculo().emitir(regular)));
        System.out.println();
        System.out.println(recuar(new AtestadoFrequencia().emitir(regular)));

        System.out.println();
        System.out.println("2) Tentativa de emitir Declaracao de Vinculo para aluno IRREGULAR");
        try {
            new DeclaracaoVinculo().emitir(irregular);
        } catch (IllegalStateException e) {
            System.out.println("   [erro] " + e.getMessage());
        }
        System.out.println("   >> CORRECAO: como emitir() e final em DocumentoAcademico, a validacao");
        System.out.println("      sempre ocorre antes do log. O aluno irregular 2024002 NAO deixou rastro!");
        System.out.println("      Registros no log: " + LogAcademico.getRegistros());

        System.out.println();
        System.out.println("3) Ciclo de vida da matricula com o padrao State (Etapas 4 e 5)");
        Matricula m = new Matricula(regular, "DSM-2A");
        System.out.println("   situacao inicial: " + m.getSituacao());
        m.confirmar();
        System.out.println("   apos confirmar:   " + m.getSituacao());
        m.trancar();
        System.out.println("   apos trancar:     " + m.getSituacao());
        m.confirmar();
        System.out.println("   apos confirmar:   " + m.getSituacao());
        m.cancelar();
        System.out.println("   apos cancelar:    " + m.getSituacao());
        try {
            m.confirmar();
        } catch (IllegalStateException e) {
            System.out.println("   [erro] " + e.getMessage());
        }

        System.out.println();
        System.out.println("4) Transicao para o novo estado Concluida (Etapa 5)");
        Matricula m2 = new Matricula(regular, "DSM-3A");
        m2.confirmar();
        System.out.println("   situacao antes:   " + m2.getSituacao());
        m2.concluir();
        System.out.println("   apos concluir:    " + m2.getSituacao());
        try {
            m2.cancelar();
        } catch (IllegalStateException e) {
            System.out.println("   [erro ao cancelar matricula concluida] " + e.getMessage());
        }
    }

    private static String recuar(String texto) {
        StringBuilder saida = new StringBuilder();
        for (String linha : texto.split("\n")) {
            saida.append("     ").append(linha).append("\n");
        }
        return saida.toString().stripTrailing();
    }
}
