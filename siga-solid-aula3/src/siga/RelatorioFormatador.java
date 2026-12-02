package siga;

import java.util.List;

/**
 * Responsabilidade Única (SRP): Apenas COMUNICAÇÃO e envio de mensagens.
 * Motivo para mudar: Alteração de provedor de e-mail, protocolo SMTP ou regras de envio.
 */
public class RelatorioFormatador {

    public String formatar(List<Aluno> alunos) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Relatório de Alunos ===\n");
        for (Aluno aluno : alunos) {
            sb.append(aluno.getMatricula())
              .append(" - ")
              .append(aluno.getNome())
              .append(" - média: ")
              .append(aluno.getMedia())
              .append("\n");
        }
        return sb.toString();
    }
}