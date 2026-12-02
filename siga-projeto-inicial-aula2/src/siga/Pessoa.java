package siga;

/**
 * Classe base para as pessoas que participam do sistema acadêmico.
 *
 * Centraliza os dados comuns de nome e situação de atividade.
 */
public abstract class Pessoa {

    private String nome;
    private boolean ativo;

    public Pessoa(String nome) {
        setNome(nome);
        this.ativo = true;
    }

    public Pessoa(String nome, boolean ativo) {
        setNome(nome);
        this.ativo = ativo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio.");
        }
        this.nome = nome.trim();
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}