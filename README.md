# SIGA — Padrões Estruturais (Adapter e Facade)

**Técnicas de Programação II (TP2) · Aula 10** — CST em Desenvolvimento de Software Multiplataforma · Fatec de Porto Ferreira

Este repositório contém a entrega da atividade prática de refatoração para eliminação de dívida técnica estrutural, implementando os padrões estruturais **Adapter** e **Facade**.

## 💡 1. Padrão Adapter
### Diagnóstico da Divergência (Deslize 1 e 2)
A conversão do formato do webservice da Secretaria Legado (que devolve um array de `String[]` e onde a situação do aluno poderia vir como um caractere em formato "A" maiúsculo ou "a" minúsculo) ocorria em dois pontos diferentes do sistema (`ImportadorAlunos` e `RelatorioSituacao`).
Isso gerou uma falha clássica de duplicação de regra de negócio: como a formatação foi implementada duas vezes, apenas uma delas tratava o `"a"` minúsculo adequadamente. Assim, **a mesma aluna ("Ana Pereira - 2024003") era exibida como inativa na importação e como ativa no relatório**. Além disso, o sistema estava acoplado a uma classe concreta de um sistema que a equipe sequer possui o controle de código (`SecretariaLegadoWS`).

### Justificativa e Solução
Para corrigir isso sem modificar a classe `SecretariaLegadoWS` (o que não era permitido nem recomendado), implementamos o **Padrão Adapter**.
1. **Interface (`FonteDeAlunos`)**: O sistema passa a depender de uma interface estável e alinhada ao domínio que sempre retorna uma `List<Aluno>`.
2. **Adaptador (`AdaptadorSecretariaLegado`)**: Ele envelopa o sistema legado por composição, extrai os arrays de String e aplica a conversão do "A/a" ignorando a caixa alta de forma centralizada (`equalsIgnoreCase`).
Agora a aluna aparece com a situação correta em todos os lugares.

## ⚙️ 2. Padrão Facade
### Diagnóstico do Alto Acoplamento na UI (Deslize 3)
A classe `TelaMatricula` apresentava um nível altíssimo de acoplamento com o subsistema. Para realizar uma única matrícula, a Tela conhecia SEIS colaboradores (`ValidadorCpf`, `AlunoDAO`, `ControleVagas`, `CalculadoraDesconto`, `MatriculaDAO`, `NotificadorEmail`). Pior do que conhecer seis classes, a Tela orquestrava a ordem exata na qual elas deveriam ser acionadas, violando a regra de que a apresentação deve ser "burra" quanto à regra de negócio. Se o desenvolvedor quisesse reaproveitar essa ação para criar uma importação via API no futuro, toda essa orquestração teria que ser copiada e colada.

### Justificativa e Solução
Aplicamos o **Padrão Facade** introduzindo a `FachadaMatricula`. A Fachada agora é o componente responsável por orquestrar essas seis peças do subsistema de acordo com o fluxo da regra de negócio (validar, buscar, checar vaga, calcular desconto, persistir e notificar).
A `TelaMatricula` foi aliviada de suas responsabilidades, passando a possuir apenas **um colaborador** (a `FachadaMatricula`). Seu papel se tornou puramente UI: chamar o método e tratar exceções exibindo mensagens simpáticas ao usuário, reduzindo drasticamente o acoplamento do sistema.

## 🚀 Como compilar e executar

```bash
# 1. Compilar (a saída vai para a pasta "bin")
javac -d bin src/siga/*.java

# 2. Executar
java -cp bin siga.Main
```
