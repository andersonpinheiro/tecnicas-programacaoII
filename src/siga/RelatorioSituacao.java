package siga;

/**
 * DESLIZE 1 (parte B) — a MESMA conversão, escrita de novo, em outro lugar.
 *
 * CORREÇÃO: Com o Adapter, a conversão fica em um lugar só. Esta classe
 * apenas consome a abstração sem precisar lidar com parse de arrays de Strings.
 */
public class RelatorioSituacao {

    private final FonteDeAlunos fonteDeAlunos;

    public RelatorioSituacao(FonteDeAlunos fonteDeAlunos) {
        this.fonteDeAlunos = fonteDeAlunos;
    }

    public void imprimir() {
        System.out.println("   Situação segundo o relatório:");
        for (Aluno aluno : fonteDeAlunos.buscarTodos()) {
            System.out.println("     " + aluno);
        }
    }
}
