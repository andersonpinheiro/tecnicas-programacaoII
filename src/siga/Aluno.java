package siga;

/**
 * Representa um aluno do sistema acadêmico.
 *
 * Mantém a matrícula e a média do aluno, validando os dados antes de
 * armazená-los.
 */
public class Aluno extends Pessoa {

    private String matricula;
    private double media;

    public Aluno(String nome, String matricula) {
        super(nome);
        setMatricula(matricula);
        this.media = 0.0;
    }

    public Aluno(String nome, String matricula, double media, boolean ativo) {
        super(nome, ativo);
        setMatricula(matricula);
        setMedia(media);
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("A matrícula não pode ser nula ou vazia.");
        }
        this.matricula = matricula.trim();
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        if (media < 0.0 || media > 10.0) {
            throw new IllegalArgumentException("A média deve estar entre 0.0 e 10.0.");
        }
        this.media = media;
    }
}