package siga;

/**
 * Representa um professor responsável por atividades acadêmicas.
 *
 * O professor herda de {@link Pessoa} os dados comuns e possui um código
 * SIAPE próprio.
 */
public class Professor extends Pessoa {

    private String siape;

    public Professor(String nome, String siape) {
        super(nome);
        setSiape(siape);
    }

    public Professor(String nome, String siape, boolean ativo) {
        super(nome, ativo);
        setSiape(siape);
    }

    public String getSiape() {
        return siape;
    }

    public void setSiape(String siape) {
        if (siape == null || siape.trim().isEmpty()) {
            throw new IllegalArgumentException("O SIAPE não pode ser nulo ou vazio.");
        }
        this.siape = siape.trim();
    }
}