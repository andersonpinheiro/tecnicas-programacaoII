package siga;

/**
 * Responsabilidade Única (SRP): Apenas COMUNICAÇÃO e envio de e-mail.
 */
public class ServicoEmail {

    public void enviarPorEmail(String conteudo, String destinatario) {
        System.out.println("[email] Enviando relatório para: " + destinatario);
        System.out.println(conteudo);
    }
}