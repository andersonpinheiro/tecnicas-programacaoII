package siga;

public class TesteFactory {
    public static void main(String[] args) {
        FabricaPainel fabrica = new FabricaPainel();
        Painel painel = fabrica.criar("ALUNO");

        GerenciadorLogin login = new GerenciadorLogin();
        Painel painelFactoryMethod = login.montarPainel(new CriadorPainelProfessor());

        if (painel == null || painelFactoryMethod == null) {
            throw new IllegalStateException("Criação de painel falhou");
        }
    }
}
