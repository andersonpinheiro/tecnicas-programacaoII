package siga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa uma turma de uma disciplina e seu professor responsável.
 *
 * A turma mantém a coleção de alunos matriculados e impede duplicidades.
 */
public class Turma {

    private String codigo;
    private String disciplina;
    private Professor professor;
    private List<Aluno> alunos;

    public Turma(String codigo, String disciplina, Professor professor) {
        setCodigo(codigo);
        setDisciplina(disciplina);
        setProfessor(professor);
        this.alunos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código da turma não pode ser nulo ou vazio.");
        }
        this.codigo = codigo.trim();
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        if (disciplina == null || disciplina.trim().isEmpty()) {
            throw new IllegalArgumentException("A disciplina não pode ser nula ou vazia.");
        }
        this.disciplina = disciplina.trim();
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("O professor responsável não pode ser nulo.");
        }
        this.professor = professor;
    }

    public List<Aluno> getAlunos() {
        return Collections.unmodifiableList(alunos);
    }

    public void matricularAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno inválido para matrícula.");
        }
        if (!alunos.contains(aluno)) {
            alunos.add(aluno);
        }
    }

    public void desmatricularAluno(Aluno aluno) {
        alunos.remove(aluno);
    }

    public int getQuantidadeAlunos() {
        return alunos.size();
    }
}