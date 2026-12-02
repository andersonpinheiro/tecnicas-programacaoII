package siga;

import java.util.List;

/**
 * Serviço de domínio responsável pelas regras de matrícula e emissão de relatório
 * de alunos, desacoplado da tecnologia de persistência via {@link AlunoDAO} (SRP e DIP).
 */
public class ServicoMatricula {

    private final AlunoDAO dao;

    /**
     * Cria o serviço recebendo a implementação de persistência por injeção de dependência.
     *
     * @param dao repositório de alunos utilizado nas operações de gravação e consulta; não deve ser nulo
     * @throws IllegalArgumentException se {@code dao} for {@code null}
     */
    public ServicoMatricula(AlunoDAO dao) {
        if (dao == null) {
            throw new IllegalArgumentException("O AlunoDAO não pode ser nulo.");
        }
        this.dao = dao;
    }

    /**
     * Valida as regras acadêmicas do aluno e efetiva sua inserção no repositório.
     *
     * @param aluno aluno a matricular; sua média deve estar no intervalo fechado {@code [0.0, 10.0]}
     * @throws IllegalArgumentException se {@code aluno} for {@code null} ou se a média estiver fora de {@code [0.0, 10.0]}
     */
    public void matricular(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo.");
        }
        if (aluno.getMedia() < 0 || aluno.getMedia() > 10) {
            throw new IllegalArgumentException("Média inválida: " + aluno.getMedia());
        }

        dao.inserir(aluno);
    }

    /**
     * Consulta todos os alunos cadastrados no {@link AlunoDAO} configurado e imprime
     * o relatório consolidado no console.
     */
    public void gerarRelatorio() {
        System.out.println("=== Relatório de Alunos ===");

        List<Aluno> alunos = dao.listarTodos();
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula().isEmpty()) {
                System.out.println(aluno.getNome());
            } else {
                System.out.println(aluno.toString());
            }
        }
    }
}
