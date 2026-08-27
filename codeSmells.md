# Diagnóstico de Code Smells — SIGA

Relatório técnico de indícios de mau cheiro de código identificados no código original da atividade.

---

## 1. Classe Deus / Responsabilidade Divergente (Large Class / Divergent Change)
* **Localização:** Classe `RelatorioAluno`.
* **Problema:** A classe concentrava formatação de layout de texto, persistência direta em arquivo e regras de comunicação/envio de e-mails.
* **Princípio Violado:** Princípio da Responsabilidade Única (**SRP**).
* **Solução Aplicada:** Decomposição em três classes coesas: `RelatorioFormatador`, `RelatorioRepositorio` e `ServicoEmail`.

---

## 2. Instruções Condicionais Extensas (Switch / Conditional Statements)
* **Localização:** Método `calcularMensalidade` na classe `Matricula`.
* **Problema:** Encadeamento de `if/else` dependendo de literais do tipo de desconto (`"BOLSISTA"`, `"CONVENIO"`, `"FUNCIONARIO"`), forçando a edição da classe a cada nova regra de negócio.
* **Princípio Violado:** Princípio Aberto/Fechado (**OCP**).
* **Solução Aplicada:** Aplicação de polimorfismo através da interface `Desconto` e classes concretas (`DescontoBolsista`, `DescontoConvenio`, `DescontoFuncionario`, `DescontoSemDesconto`).

---

## 3. Acoplamento Forte / Dependência Direta de Implementação
* **Localização:** Atributo `gravador` na classe `Matricula`.
* **Problema:** Instanciação direta com `new GravadorMySQL()`, amarrando a regra de matrícula ao driver de banco de dados e impedindo a substituição por outro mecanismo (como PostgreSQL ou mock de testes).
* **Princípio Violado:** Princípio da Inversão de Dependência (**DIP**).
* **Solução Aplicada:** Criação da interface abstrata `MatriculaRepositorio` e injeção da dependência via construtor da classe `Matricula`.

---

## 4. Rigidez de Design
* **Localização:** Integração geral entre `Matricula`, descontos e persistência.
* **Problema:** Qualquer pequena extensão de regra exigia alterações em múltiplos pontos já compilados e testados, aumentando o risco de regressões no sistema.
* **Conceito Prejudicado:** Baixa coesão e alto acoplamento.
* **Solução Aplicada:** Desacoplamento através de abstrações e aumento da coesão interna dos módulos.