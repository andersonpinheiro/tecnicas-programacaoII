package siga;

/**
 * Subclasse concreta do padrão Template Method.
 * Define apenas o corpo específico do Histórico Escolar, herdando o rito
 * invariante e a assinatura digital padrão de DocumentoAcademico.
 */
public class HistoricoEscolar extends DocumentoAcademico {

    @Override
    protected String corpo(Aluno aluno) {
        return "HISTORICO ESCOLAR\n"
             + aluno.getNome()
             + "\nCarga horaria cumprida: "
             + aluno.getCargaCumprida()
             + "h";
    }

    @Override
    protected String getTipoLog() {
        return "HISTORICO";
    }
}
