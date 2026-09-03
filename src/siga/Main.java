package siga;

/**
 * Ponto de entrada do SIGA (código INICIAL da atividade da Aula 5).
 *
 * Demonstra, em execução, a criação de painéis por perfil. O programa
 * FUNCIONA — mas a classe GerenciadorLogin precisa ser modificada a cada
 * novo perfil. Sua tarefa é encapsular essa criação com a Simple Factory e,
 * depois, com o padrão Factory Method.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade Factory (Simple Factory + Factory Method) ===\n");

        GerenciadorLogin login = new GerenciadorLogin();

        System.out.println("-- Simple Factory --");
        login.montarPainel("ALUNO");
        System.out.println();
        login.montarPainel("PROFESSOR");
        System.out.println();
        login.montarPainel("COORDENADOR");

        System.out.println("\n-- Factory Method --");
        login.montarPainel(new CriadorPainelAluno());
        System.out.println();
        login.montarPainel(new CriadorPainelProfessor());
        System.out.println();
        login.montarPainel(new CriadorPainelCoordenador());

        System.out.println("\n-- Novo perfil sem alterar o código existente --");
        PainelSecretaria painelSecretaria = new PainelSecretaria();
        painelSecretaria.montar();
    }
}
