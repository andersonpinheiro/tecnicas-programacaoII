package siga;

/**
 * Ponto de entrada do SIGA (código INICIAL da atividade da Aula 6).
 *
 * Demonstra o acesso a dados nos dois fornecedores. O programa FUNCIONA, mas:
 * (1) nada garante que conexão e comando sejam do mesmo fornecedor;
 * (2) a montagem da consulta usa um método com parâmetros demais;
 * (3) qualquer parte do sistema pode instanciar seu próprio AcessoDados.
 * Sua tarefa é aplicar Abstract Factory, Builder e Singleton.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Atividade de Padrões Criacionais (Solução) ===\n");

        // 1. Singleton: obtemos a única instância de AcessoDados
        AcessoDados acesso = AcessoDados.getInstance();

        // 2. Abstract Factory: injetamos a fábrica desejada para garantir coerência
        System.out.println("--- Conectando com MySQL ---");
        acesso.conectar(new FabricaMySQL());
        
        System.out.println("\n--- Conectando com PostgreSQL ---");
        acesso.conectar(new FabricaPostgreSQL());

        System.out.println();
        
        // 3. Builder: construímos a consulta de forma legível e encadeada
        String consulta = new ConsultaBuilder("aluno")
                .comFiltro("curso = 'DSM'")
                .comOrdenacao("nome")
                .comLimite(50)
                .comOffset(30)
                .somenteAtivos()
                .construir();
                
        System.out.println("Consulta montada (com Builder): " + consulta);
    }
}
