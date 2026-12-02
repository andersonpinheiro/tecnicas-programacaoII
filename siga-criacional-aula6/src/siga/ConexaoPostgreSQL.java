package siga;

public class ConexaoPostgreSQL implements Conexao {
    public void abrir() {
        System.out.println("[PostgreSQL] conexão aberta");
    }
}
