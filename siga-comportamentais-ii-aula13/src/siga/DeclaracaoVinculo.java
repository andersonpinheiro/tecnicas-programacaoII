package siga;

/**
 * Subclasse concreta do padrão Template Method.
 * Como o método emitir(Aluno) é final na superclasse DocumentoAcademico, a
 * validação sempre ocorre antes do registro no log, impedindo que alunos
 * irregulares deixem rastro de emissão.
 */
public class DeclaracaoVinculo extends DocumentoAcademico {

    @Override
    protected String corpo(Aluno aluno) {
        return "DECLARACAO DE VINCULO\n"
             + "Declaramos que "
             + aluno.getNome()
             + " possui vinculo ativo com esta instituicao.";
    }

    @Override
    protected String getTipoLog() {
        return "DECLARACAO";
    }
}
