# SIGA — Padrões Criacionais Aplicados

**Técnicas de Programação II (TP2) · Aula 6** — CST em Desenvolvimento de Software Multiplataforma · Fatec de Porto Ferreira

Este repositório contém a entrega da atividade prática da Aula 6, na qual o sistema SIGA original foi refatorado utilizando os Padrões de Projeto Criacionais. 

O código agora possui a sua criação de objetos encapsulada e controlada de forma limpa, garantindo estabilidade e fácil manutenibilidade na conexão com os bancos de dados (MySQL e PostgreSQL).

## 💡 Padrões Aplicados

Para resolver os problemas arquiteturais iniciais, as seguintes abordagens foram aplicadas:

1. **Abstract Factory**: Foi criada uma `FabricaBanco` com fábricas concretas (`FabricaMySQL` e `FabricaPostgreSQL`). Isso garantiu que uma `Conexao` do MySQL jamais será utilizada acidentalmente com um `Comando` do PostgreSQL, gerando famílias seguras de objetos.
2. **Builder**: Foi criada a classe `ConsultaBuilder`, substituindo o método construtor telescópico (com muitos parâmetros). Agora a string de consulta (SQL) é construída de maneira fluente, com encadeamentos passo-a-passo (ex: `.comFiltro().comLimite()`).
3. **Singleton**: O `AcessoDados` foi restrito a uma única instância no sistema, cujo acesso é sempre feito através do método `getInstance()`, garantindo controle rigoroso e ponto global de contato com o banco.

Além do código-fonte, o diagnóstico detalhado e o **Diagrama de Classes UML** desta implementação estão localizados no arquivo [diagrama.md](./diagrama.md) (e no [solucao.md](./solucao.md)).

## 📂 Estrutura do projeto refatorado

```text
siga-criacionais/
├── solucao.md                (Diagnóstico da atividade)
├── diagrama.md               (Diagrama de Classes em UML)
└── src/
    └── siga/
        ├── AcessoDados.java          (Singleton)
        ├── ConsultaBuilder.java      (Builder)
        ├── FabricaBanco.java         (Interface Abstract Factory)
        ├── FabricaMySQL.java         (Fábrica Concreta)
        ├── FabricaPostgreSQL.java    (Fábrica Concreta)
        ├── Conexao.java              (Interface Produto A)
        ├── Comando.java              (Interface Produto B)
        ├── ConexaoMySQL.java         (Produto Concreto)
        ├── ComandoMySQL.java         (Produto Concreto)
        ├── ConexaoPostgreSQL.java    (Produto Concreto)
        ├── ComandoPostgreSQL.java    (Produto Concreto)
        └── Main.java                 (Ponto de entrada demonstrando as aplicações)
```

## 🚀 Como compilar e executar

Pré-requisito: JDK 17 ou superior (`java -version` para verificar).

```bash
# 1. Compilar (a saída vai para a pasta "bin")
javac -d bin src/siga/*.java

# 2. Executar
java -cp bin siga.Main
```
