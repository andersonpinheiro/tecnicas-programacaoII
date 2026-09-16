# Diagrama de Classes UML (Padrões Criacionais)

O diagrama abaixo evidencia os três padrões aplicados no projeto:
- **Abstract Factory:** `FabricaBanco`, `FabricaMySQL`, `FabricaPostgreSQL` e seus produtos.
- **Builder:** `ConsultaBuilder` (montagem de partes opcionais).
- **Singleton:** `AcessoDados` (gerador com instância única).

```mermaid
classDiagram
    %% --- Padrão Singleton & Cliente ---
    class AcessoDados {
        - AcessoDados instancia$
        - AcessoDados()
        + getInstance()$ AcessoDados
        + conectar(FabricaBanco fabrica) void
    }

    %% --- Padrão Builder ---
    class ConsultaBuilder {
        - String tabela
        - String filtro
        - String ordenacao
        - int limite
        - int offset
        - boolean somenteAtivos
        + ConsultaBuilder(String tabela)
        + comFiltro(String filtro) ConsultaBuilder
        + comOrdenacao(String ordenacao) ConsultaBuilder
        + comLimite(int limite) ConsultaBuilder
        + comOffset(int offset) ConsultaBuilder
        + somenteAtivos() ConsultaBuilder
        + construir() String
    }

    %% --- Padrão Abstract Factory ---
    class FabricaBanco {
        <<interface>>
        + criarConexao() Conexao
        + criarComando() Comando
    }

    class FabricaMySQL {
        + criarConexao() Conexao
        + criarComando() Comando
    }

    class FabricaPostgreSQL {
        + criarConexao() Conexao
        + criarComando() Comando
    }

    %% --- Produtos (Famílias) ---
    class Conexao {
        <<interface>>
        + abrir() void
    }

    class Comando {
        <<interface>>
        + executar(String sql) void
    }

    class ConexaoMySQL {
        + abrir() void
    }
    class ComandoMySQL {
        + executar(String sql) void
    }

    class ConexaoPostgreSQL {
        + abrir() void
    }
    class ComandoPostgreSQL {
        + executar(String sql) void
    }

    %% --- Relacionamentos ---
    AcessoDados ..> FabricaBanco : usa
    AcessoDados ..> ConsultaBuilder : usa (no cliente)

    FabricaBanco <|.. FabricaMySQL : implements
    FabricaBanco <|.. FabricaPostgreSQL : implements

    Conexao <|.. ConexaoMySQL : implements
    Conexao <|.. ConexaoPostgreSQL : implements
    Comando <|.. ComandoMySQL : implements
    Comando <|.. ComandoPostgreSQL : implements

    FabricaMySQL ..> ConexaoMySQL : cria
    FabricaMySQL ..> ComandoMySQL : cria
    FabricaPostgreSQL ..> ConexaoPostgreSQL : cria
    FabricaPostgreSQL ..> ComandoPostgreSQL : cria
```
