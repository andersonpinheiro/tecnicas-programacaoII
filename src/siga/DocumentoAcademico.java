package siga;

import java.time.LocalDate;

/**
 * Padrão Template Method (AbstractClass): define o esqueleto invariante do rito
 * de emissão de documentos acadêmicos em um método-template declarado final,
 * garantindo em tempo de compilação que nenhuma subclasse possa inverter a ordem
 * dos passos (validar -> cabeçalho -> corpo -> rodapé -> registrar no log).
 */
public abstract class DocumentoAcademico {

    public final String emitir(Aluno aluno) {
        validar(aluno);

        StringBuilder documento = new StringBuilder();
        documento.append(cabecalho());
        documento.append(corpo(aluno));
        documento.append(rodape());

        registrarEmissao(aluno);
        return documento.toString();
    }

    protected void validar(Aluno aluno) {
        if (!aluno.isRegular()) {
            throw new IllegalStateException(
                    "Aluno irregular: " + aluno.getMatricula());
        }
    }

    protected String cabecalho() {
        return "FATEC DE PORTO FERREIRA\n"
             + "Sistema de Gestao Academica\n---\n";
    }

    protected abstract String corpo(Aluno aluno);

    protected String rodape() {
        StringBuilder texto = new StringBuilder();
        texto.append("\n---\nEmitido em ").append(LocalDate.now());
        if (exigeAssinatura()) {
            texto.append("\nAssinado digitalmente pela secretaria academica.");
        }
        return texto.toString();
    }

    protected boolean exigeAssinatura() {
        return true;
    }

    protected abstract String getTipoLog();

    protected void registrarEmissao(Aluno aluno) {
        LogAcademico.registrar(getTipoLog(), aluno);
    }
}

