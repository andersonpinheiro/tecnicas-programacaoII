package siga;

/**
 * Subclasse concreta do padrão Template Method.
 * Utiliza o método gancho (hook) exigeAssinatura() retornando false para
 * dispensar a linha de assinatura digital no rodapé.
 */
public class AtestadoFrequencia extends DocumentoAcademico {

    @Override
    protected String corpo(Aluno aluno) {
        return "ATESTADO DE FREQUENCIA\n"
             + aluno.getNome();
    }

    @Override
    protected boolean exigeAssinatura() {
        return false;
    }

    @Override
    protected String getTipoLog() {
        return "ATESTADO";
    }
}
