package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementação em memória de {@link AlunoDAO} apoiada por {@link ArrayList}.
 *
 * <p>Garante unicidade de matrícula em {@link #inserir(Aluno)}, retorna cópia defensiva
 * em {@link #listarTodos()} para proteger o encapsulamento e falha explicitamente com
 * exceção quando {@link #atualizar(Aluno)} ou {@link #remover(String)} recebem uma
 * matrícula inexistente.</p>
 */
public class AlunoDAOMemoria implements AlunoDAO {

    private final List<Aluno> armazem = new ArrayList<>();

    @Override
    public void inserir(Aluno aluno) {
        if (buscarPorMatricula(aluno.getMatricula()) != null) {
            throw new IllegalStateException("Matrícula já cadastrada no sistema.");
        }
        armazem.add(aluno);
    }

    @Override
    public Aluno buscarPorMatricula(String matricula) {
        for (Aluno aluno : armazem) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }
        }
        return null;
    }

    @Override
    public List<Aluno> listarTodos() {
        return new ArrayList<>(armazem);
    }

    @Override
    public void atualizar(Aluno aluno) {
        Aluno encontrado = buscarPorMatricula(aluno.getMatricula());
        if (encontrado == null) {
            throw new IllegalArgumentException("Aluno não encontrado para atualização.");
        }
        int index = armazem.indexOf(encontrado);
        armazem.set(index, aluno);
    }

    @Override
    public void remover(String matricula) {
        Aluno encontrado = buscarPorMatricula(matricula);
        if (encontrado == null) {
            throw new IllegalArgumentException("Não é possível remover: matrícula não encontrada.");
        }
        armazem.remove(encontrado);
    }
}
