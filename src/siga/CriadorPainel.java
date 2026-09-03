package siga;

public abstract class CriadorPainel {

    public final Painel montarPainel() {
        Painel painel = criarPainel();
        painel.montar();
        return painel;
    }

    protected abstract Painel criarPainel();
}
