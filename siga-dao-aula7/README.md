# SIGA — Padrões Estruturais e DAO

**Técnicas de Programação II (TP2) · Aula 7** — CST em Desenvolvimento de Software Multiplataforma · Fatec de Porto Ferreira

Este repositório contém a entrega da atividade prática da Aula 7. O sistema original misturava regras de negócio e jargões de banco de dados, e foi integralmente refatorado para utilizar o padrão de projeto **DAO (Data Access Object)**, juntamente com os princípios SOLID de Inversão de Dependência (DIP) e Responsabilidade Única (SRP).

## 💡 O que foi feito

Para assegurar que o código-fonte seja manutenível e extensível, as seguintes mudanças foram efetuadas:

1. **Separação de Responsabilidades (SRP)**: A regra de negócio que valida a matrícula (`ServicoMatricula`) foi isolada dos scripts SQL.
2. **Inversão de Dependência (DIP)**: O `ServicoMatricula` agora depende unicamente da abstração de domínio `AlunoDAO`, não possuindo vínculo com tecnologias reais de persistência.
3. **Padrão DAO**: Foi construída uma interface `AlunoDAO` sem jargões de banco, possuindo métodos da linguagem de domínio (ex: `inserir`, `listarTodos`).
4. **Implementações intercambiáveis**: 
   - `AlunoDAOBancoSimulado` lida com as operações transacionais reais via strings SQL.
   - `AlunoDAOMemoria` lida com testes e execuções seguras armazenando os objetos puramente em um Mapa de memória.

Um relatório com o **Diagnóstico detalhado** foi registrado em [solucao.md](./solucao.md).

## 📂 Estrutura do projeto refatorado

```text
siga-dao-aula7/
├── .gitignore                (Configurações de arquivos ignorados, ex: bin/, .DS_Store)
├── solucao.md                (Diagnóstico e reflexões do aluno sobre o código legado)
└── src/
    └── siga/
        ├── ServicoMatricula.java          (Camada de Negócio/Serviço injetada)
        ├── Aluno.java                     (Entidade de Domínio)
        ├── AlunoDAO.java                  (Interface do Padrão DAO)
        ├── AlunoDAOMemoria.java           (Implementação de memória - Map)
        ├── AlunoDAOBancoSimulado.java     (Implementação do banco em disco via SQL)
        ├── BancoSimulado.java             (Motor estático legado)
        └── Main.java                      (Ponto de entrada demonstrando o DIP)
```

## 🚀 Como compilar e executar

Pré-requisito: JDK 17 ou superior (`java -version` para verificar).

```bash
# 1. Compilar (a saída vai para a pasta "bin", excluída do versionamento via gitignore)
javac -d bin src/siga/*.java

# 2. Executar
java -cp bin siga.Main
```
