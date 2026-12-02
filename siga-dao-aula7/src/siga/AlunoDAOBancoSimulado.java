package siga;

import java.util.ArrayList;
import java.util.List;

public class AlunoDAOBancoSimulado implements AlunoDAO {

    @Override
    public void inserir(Aluno aluno) {
        String sql = "INSERT INTO aluno (nome, matricula, media) VALUES ('"
                + aluno.getNome() + "', '"
                + aluno.getMatricula() + "', "
                + aluno.getMedia() + ")";
        BancoSimulado.executar(sql, aluno.toString());
    }

    @Override
    public Aluno buscarPorMatricula(String matricula) {
        // Apenas para demonstrar a abstração; BancoSimulado guarda apenas as strings brutas
        // num cenário real, aqui haveria um SELECT e um "new Aluno()"
        return null; 
    }

    @Override
    public List<Aluno> listarTodos() {
        // Converte as linhas brutas devolvidas pelo simulador em objetos Aluno
        // Para simplificar no contexto do exercício atual (já que o relatorio original devolvia List<String>),
        // e o aluno apenas imprimia, vamos refatorar o relatorio futuramente.
        // Como o original fazia: List<String> linhas = BancoSimulado.consultar("SELECT...");
        // Para manter a fidelidade e compilar sem erros de parsing complexos nesta demonstração:
        
        List<String> linhas = BancoSimulado.consultar("SELECT nome, matricula, media FROM aluno");
        List<Aluno> alunos = new ArrayList<>();
        
        for (String linha : linhas) {
            // A linha retornada pelo banco simulado é exatamente o toString() do Aluno
            // Aqui estamos "fingindo" que o banco retornou colunas e estamos remontando o objeto.
            // Para efeitos práticos e para que não quebre, criamos um mock baseado na string.
            alunos.add(new Aluno(linha, "", 0.0));
        }
        return alunos;
    }

    @Override
    public void atualizar(Aluno aluno) {
        String sql = "UPDATE aluno SET media = " + aluno.getMedia() + " WHERE matricula = '" + aluno.getMatricula() + "'";
        BancoSimulado.executar(sql, aluno.toString());
    }

    @Override
    public void remover(String matricula) {
        String sql = "DELETE FROM aluno WHERE matricula = '" + matricula + "'";
        BancoSimulado.executar(sql, "");
    }
}
