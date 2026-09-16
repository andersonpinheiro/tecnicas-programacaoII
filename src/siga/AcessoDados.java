package siga;

/**
 * Código INICIAL da atividade — contém os problemas PROPOSITAIS a refatorar.
 *
 * PROBLEMA 1 — mistura de fornecedores (falta Abstract Factory):
 * o método conectar escolhe conexão e comando por condicionais e "new"
 * separados, sem nada que garanta que ambos sejam do MESMO fornecedor. É
 * possível, por engano, abrir uma conexão MySQL e criar um comando PostgreSQL
 * — uma combinação que quebra em tempo de execução.
 *
 * PROBLEMA 2 — construtor telescópico (falta Builder):
 * a configuração de uma consulta é passada por um método com muitos parâmetros
 * opcionais (limite, offset, ordenação, timeout...), ilegível e sujeito a erro
 * de ordem dos argumentos.
 *
 * PROBLEMA 3 — instância não controlada (falta Singleton):
 * nada impede que várias partes do sistema criem seu próprio AcessoDados,
 * quando deveria existir um único ponto de acesso ao banco.
 *
 * Tarefa:
 *   - Etapa 2: criar um Abstract Factory (ex.: FabricaBanco, com FabricaMySQL
 *     e FabricaPostgreSQL) que produza famílias coerentes de Conexao e Comando.
 *   - Etapa 3: criar um Builder para a configuração da consulta (parâmetros
 *     opcionais nomeados e encadeáveis).
 *   - Etapa 4: transformar o AcessoDados em um Singleton.
 */
public class AcessoDados {

    // Instância estática do Singleton
    private static AcessoDados instancia;

    // Construtor privado (Singleton)
    private AcessoDados() {
    }

    // Ponto de acesso global (Singleton)
    public static AcessoDados getInstance() {
        if (instancia == null) {
            instancia = new AcessoDados();
        }
        return instancia;
    }

    // Utiliza Abstract Factory para garantir a coerência
    public void conectar(FabricaBanco fabrica) {
        Conexao conexao = fabrica.criarConexao();
        Comando comando = fabrica.criarComando();
        
        conexao.abrir();
        comando.executar("SELECT * FROM aluno");
    }

    // O método montarConsulta foi removido pois a construção
    // da consulta agora é responsabilidade do ConsultaBuilder.
}
