# SIGA — Refatoração com Princípios SOLID (Aula 3)

**Técnicas de Programação II (TP2) · Aula 3** — CST em Desenvolvimento de Software Multiplataforma · Fatec de Porto Ferreira

Este módulo contém a refatoração do SIGA aplicando os princípios **SRP (Responsabilidade Única)**, **OCP (Aberto/Fechado)** e **DIP (Inversão de Dependência)** sobre o código inicial da disciplina.

## O que foi refatorado

- **SRP (Responsabilidade Única):** a antiga classe `RelatorioAluno` foi decomposta em três colaboradores coesos: `RelatorioFormatador`, `RelatorioRepositorio` e `ServicoEmail`.
- **OCP (Aberto/Fechado):** o bloco condicional de descontos em `Matricula` foi substituído pela interface [`Desconto`](src/siga/Desconto.java) e pelas implementações `DescontoBolsista`, `DescontoConvenio`, `DescontoFuncionario` e `DescontoSemDesconto`.
- **DIP (Inversão de Dependência):** a instanciação direta de `GravadorMySQL` em `Matricula` foi substituída pela interface [`MatriculaRepositorio`](src/siga/MatriculaRepositorio.java), injetada pelo construtor.
- **Correção pós-devolutiva (D7):** removidos artefatos compilados (`bin/`, `*.class`) e `.DS_Store` do versionamento, atualizado este README e corrigido `Matricula.salvar()` para lançar `IllegalStateException` em vez de falhar em silêncio caso não haja repositório configurado.

O diagnóstico detalhado dos *code smells* encontrados está registrado em [`codeSmells.md`](codeSmells.md).

## Como compilar e executar

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin src/siga/*.java
java -cp bin siga.Main
```
