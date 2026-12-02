# SIGA - Resolução da Atividade (Padrões Criacionais)

## 1. Diagnóstico

Ao analisar o código inicial (presente em `AcessoDados.java` e `Main.java`), foram identificados os seguintes problemas arquiteturais e de legibilidade:

1. **Mistura de Variações (Falta de Abstract Factory):** 
   O método `conectar` da classe `AcessoDados` instanciava separadamente a `Conexao` e o `Comando` através de blocos `if/else` baseados em uma string de fornecedor. Isso não garantia que a família de objetos instanciada fosse coerente. Por exemplo, era possível instanciar acidentalmente uma conexão MySQL com um comando PostgreSQL, resultando em falhas de execução. A criação dos objetos não estava encapsulada em fábricas especializadas.

2. **Construtor Telescópico (Falta de Builder):** 
   O método `montarConsulta` possuía uma lista muito extensa de parâmetros, sendo a maioria deles opcionais (ex: `limite`, `offset`, `ordenacao`, `timeoutSegundos`, `somenteAtivos`). Isso tornava a chamada do método extremamente ilegível no código cliente (como visto em `Main.java`) e muito propensa a erros, já que a ordem dos argumentos não é óbvia e exige passar valores fictícios (como `0` ou `null`) para parâmetros que não serão utilizados.

3. **Falta de Controle de Instância (Falta de Singleton):**
   A classe `AcessoDados` possuía um construtor público padrão, permitindo que o sistema a instanciaciasse múltiplas vezes via `new AcessoDados()`. Como se trata de um componente de acesso ao banco de dados, é ideal que haja um ponto único e centralizado (Singleton) de configuração e comunicação no sistema, evitando consumo desnecessário de recursos.

---

## 2. Diagrama de Classes UML da Solução

O diagrama abaixo ilustra a aplicação dos três padrões:
- **Abstract Factory:** A interface `FabricaBanco` e as concretas `FabricaMySQL` / `FabricaPostgreSQL` gerando as famílias de `Conexao` e `Comando`.
- **Builder:** A classe `ConsultaBuilder` fornecendo uma interface fluente para a construção da string SQL.
- **Singleton:** A classe `AcessoDados` agora possui construtor privado e instância estática controlada (`getInstance()`).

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
