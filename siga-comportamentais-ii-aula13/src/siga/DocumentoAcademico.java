package siga;

import java.time.LocalDate;

/**
 * Classe abstrata base (AbstractClass) do padrão Template Method para emissão de
 * documentos acadêmicos do SIGA.
 *
 * <p>Define o esqueleto invariante em {@link #emitir(Aluno)} como {@code final},
 * garantindo em tempo de compilação que nenhuma subclasse possa inverter a ordem
 * dos cinco passos (validar, cabeçalho, corpo, rodapé e registro em log).</p>
 */
public abstract class DocumentoAcademico {

    /**
     * Executa o rito completo e imutável de emissão do documento acadêmico.
     *
     * <p>A validação do aluno ocorre sempre antes de qualquer registro em
     * {@link LogAcademico}; portanto, alunos irregulares jamais deixam rastro no log.</p>
     *
     * @param aluno aluno solicitante do documento; deve estar em situação regular ({@code aluno.isRegular() == true})
     * @return texto completo do documento emitido contendo cabeçalho, corpo e rodapé
     * @throws IllegalStateException se o aluno estiver em situação irregular
     */
    public final String emitir(Aluno aluno) {
        validar(aluno);

        StringBuilder documento = new StringBuilder();
        documento.append(cabecalho());
        documento.append(corpo(aluno));
        documento.append(rodape());

        registrarEmissao(aluno);
        return documento.toString();
    }

    /**
     * Verifica se o aluno cumpre a pré-condição de regularidade acadêmica.
     *
     * @param aluno aluno a validar
     * @throws IllegalStateException se {@code aluno.isRegular()} retornar {@code false}
     */
    protected void validar(Aluno aluno) {
        if (!aluno.isRegular()) {
            throw new IllegalStateException(
                    "Aluno irregular: " + aluno.getMatricula());
        }
    }

    /**
     * Produz o cabeçalho institucional padrão da Fatec de Porto Ferreira.
     *
     * @return cabeçalho fixo encerrado por separador e quebra de linha
     */
    protected String cabecalho() {
        return "FATEC DE PORTO FERREIRA\n"
             + "Sistema de Gestao Academica\n---\n";
    }

    /**
     * Monta o corpo específico de cada tipo concreto de documento acadêmico.
     *
     * @param aluno aluno já validado como regular
     * @return conteúdo específico do corpo do documento
     */
    protected abstract String corpo(Aluno aluno);

    /**
     * Monta o rodapé com a data corrente de emissão e, quando {@link #exigeAssinatura()}
     * retornar {@code true}, inclui a linha de assinatura digital da secretaria.
     *
     * @return rodapé formatado do documento
     */
    protected String rodape() {
        StringBuilder texto = new StringBuilder();
        texto.append("\n---\nEmitido em ").append(LocalDate.now());
        if (exigeAssinatura()) {
            texto.append("\nAssinado digitalmente pela secretaria academica.");
        }
        return texto.toString();
    }

    /**
     * Método gancho (hook) que define se o documento inclui assinatura digital no rodapé.
     *
     * @return {@code true} por padrão; subclasses podem sobrescrever para {@code false}
     */
    protected boolean exigeAssinatura() {
        return true;
    }

    /**
     * Informa o rótulo de tipo usado ao gravar o evento em {@link LogAcademico}.
     *
     * @return identificador curto do documento (ex.: {@code "HISTORICO"}, {@code "DECLARACAO"}, {@code "ATESTADO"})
     */
    protected abstract String getTipoLog();

    /**
     * Registra a emissão concluída no {@link LogAcademico}.
     *
     * @param aluno aluno titular do documento emitido
     */
    protected void registrarEmissao(Aluno aluno) {
        LogAcademico.registrar(getTipoLog(), aluno);
    }
}
