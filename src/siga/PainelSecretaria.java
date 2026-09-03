package siga;

public class PainelSecretaria implements Painel {

    @Override
    public void montar() {
        System.out.println("=== Painel da Secretaria ===");
        System.out.println("- Agendamento de matrículas");
        System.out.println("- Controle de documentos");
        System.out.println("- Atendimento acadêmico");
    }
}
