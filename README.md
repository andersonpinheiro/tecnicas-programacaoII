# SIGA — Padrões Comportamentais I: Strategy e Observer

**Técnicas de Programação II (TP2) · Aula 12** — CST em Desenvolvimento de Software Multiplataforma · Fatec de Porto Ferreira

Este repositório contém a entrega da atividade prática da Aula 12, aplicando os padrões comportamentais **Strategy** (políticas de desconto intercambiáveis e injetadas) e **Observer** (reações desacopladas à matrícula com isolamento de falhas).

---

## 🔍 Etapa 1: Diagnóstico das Cadeias de Condicionais e da Divergência

No código inicial, o cálculo do desconto da matrícula estava implementado por meio de uma cadeia de condicionais (`if / else if`) duplicada em duas classes distintas:

1. **`Matricula.calcularValor(double valorBase)`:**
   - Bolsista (`aluno.isBolsista()`): multiplica por `0.50` (50% de desconto).
   - Servidor (`aluno.isServidor()`): multiplica por `0.80` (20% de desconto).
   - Egresso (`aluno.isEgresso()`): multiplica por `0.90` (10% de desconto).
   - Caso contrário: retorna `valorBase` integral.

2. **`GeradorBoleto.calcularValorDoBoleto(Aluno aluno, double valorBase)`:**
   - Bolsista (`aluno.isBolsista()`): multiplica por `0.50` (50% de desconto).
   - Servidor (`aluno.isServidor()`): multiplica por `0.80` (20% de desconto).
   - **Ponto exato da divergência:** o ramo `else if (aluno.isEgresso())` **não existia** em `GeradorBoleto`, caindo diretamente no retorno do `valorBase` sem desconto.

### Aluna Afetada
- **Ana Pereira (`2024003`)**, cadastrada como **egressa** (`egresso = true`): sobre o valor base de **R\$ 800,00**, o sistema calculava **R\$ 720,00** na matrícula (10% de desconto), mas emitia o boleto cobrando **R\$ 800,00** (valor integral).

---

## 🎯 Etapas 2 e 3: Padrão Strategy nas Políticas de Desconto

### Solução Aplicada
1. Criada a interface [`PoliticaDesconto`](src/siga/PoliticaDesconto.java) com os métodos `aplicar(double valorBase)` e `getDescricao()`.
2. Implementadas as quatro políticas concretas, garantindo que **cada percentual exista em um único lugar do projeto**:
   - [`SemDesconto`](src/siga/SemDesconto.java): mantém 100% do valor base.
   - [`DescontoBolsista`](src/siga/DescontoBolsista.java): aplica 50% de desconto (`0.50`).
   - [`DescontoServidor`](src/siga/DescontoServidor.java): aplica 20% de desconto (`0.80`).
   - [`DescontoEgresso`](src/siga/DescontoEgresso.java): aplica 10% de desconto (`0.90`).
3. Refatorada [`Matricula`](src/siga/Matricula.java) para receber `PoliticaDesconto` pronta via injeção no construtor e delegar o cálculo em `calcularValor(valorBase)`. Nenhuma estrutura `if` foi mantida dentro de `Matricula` (quem escolhe a política é quem monta a matrícula).
4. Refatorado [`GeradorBoleto`](src/siga/GeradorBoleto.java) para usar a mesma política associada à `Matricula`, eliminando qualquer possibilidade de divergência entre o valor da matrícula e o valor do boleto (**Ana Pereira agora paga R\$ 720,00 em ambos**).

---

## 🔔 Etapas 4 e 5: Padrão Observer e Isolamento de Falhas nas Reações

### Problema Anterior
A classe `FachadaMatricula` acoplava diretamente quatro reações ao fato consumado da matrícula (`NotificadorEmail`, `PainelVagas`, `AvisoCoordenacao` e `RegistroAuditoria`). Além de violar o Princípio Aberto/Fechado (toda nova reação exigia editar a fachada), as chamadas eram sequenciais e desprotegidas: quando `AvisoCoordenacao` lançava exceção, o `RegistroAuditoria` que vinha na linha seguinte nunca era executado.

### Solução Aplicada
1. Criada a interface [`OuvinteMatricula`](src/siga/OuvinteMatricula.java) com o método `aoMatricular(Matricula matricula)`.
2. Criada a classe [`PublicadorMatricula`](src/siga/PublicadorMatricula.java) com `registrar`, `remover` e `publicar`:
   - O método `publicar` percorre uma **cópia defensiva** da lista de ouvintes (`new ArrayList<>(ouvintes)`).
   - Cada chamada a `ouvinte.aoMatricular(matricula)` é protegida por um bloco `try / catch (RuntimeException e)` que registra a falha no console e prossegue para o próximo ouvinte, garantindo **isolamento de falhas**.
3. As quatro reações originais ([`NotificadorEmail`](src/siga/NotificadorEmail.java), [`PainelVagas`](src/siga/PainelVagas.java), [`AvisoCoordenacao`](src/siga/AvisoCoordenacao.java) e [`RegistroAuditoria`](src/siga/RegistroAuditoria.java)) passaram a implementar `OuvinteMatricula`.
4. [`FachadaMatricula`](src/siga/FachadaMatricula.java) preservou a orquestração dos passos da matrícula (criar a `Matricula` e salvá-la no armazém) e passou a delegar as reações a `publicador.publicar(nova)`.
5. **Etapa 5 (Prova de Extensibilidade):** Criada a 5ª reação [`EstatisticaOcupacao`](src/siga/EstatisticaOcupacao.java) e registrada no `Main` com `publicador.registrar(new EstatisticaOcupacao())`, **sem alterar uma única linha de `FachadaMatricula`**.

---

## 🚀 Como Compilar e Executar

Na pasta do projeto:

```bash
# 1. Compilar para o diretório bin/
mkdir -p bin
javac -encoding UTF-8 -d bin src/siga/*.java

# 2. Executar o programa principal
java -cp bin siga.Main
```

### Saída Esperada da Execução

```text
=== SIGA - Aula 12: Strategy e Observer (Refatorado) ===

1) Politicas de desconto injetadas via Strategy (Etapas 2 e 3)
   Maria Silva    matricula (Desconto bolsista (50%)): R$ 400,00
   [boleto] Maria Silva (Desconto bolsista (50%)): R$ 400,00
   Joao Souza     matricula (Desconto servidor (20%)): R$ 640,00
   [boleto] Joao Souza (Desconto servidor (20%)): R$ 640,00
   Ana Pereira    matricula (Desconto egresso (10%)): R$ 720,00
   [boleto] Ana Pereira (Desconto egresso (10%)): R$ 720,00
   Carlos Almeida matricula (Sem desconto (integral)): R$ 800,00
   [boleto] Carlos Almeida (Sem desconto (integral)): R$ 800,00
   >> CORRECAO: Ana Pereira paga R$ 720,00 tanto na matricula quanto no boleto!

2) Reacoes desacopladas com Observer e isolamento de falhas (Etapas 4 e 5)
   Matriculando Maria Silva em DSM-2A:
   [e-mail] confirmacao para Maria Silva
   [painel] vagas de DSM-2A atualizadas
   [alerta-publicador] falha isolada no ouvinte AvisoCoordenacao: servico de aviso indisponivel para DSM-2A
   [auditoria] MATRICULA - 2024001
   [estatistica] ocupacao atualizada de DSM-2A: 1 aluno(s) matriculado(s)

   Matriculando Ana Pereira em DSM-2B (mesmo com falha no AvisoCoordenacao, a auditoria e a estatistica continuam):
   [e-mail] confirmacao para Ana Pereira
   [painel] vagas de DSM-2B atualizadas
   [alerta-publicador] falha isolada no ouvinte AvisoCoordenacao: servico de aviso indisponivel para DSM-2B
   [auditoria] MATRICULA - 2024003
   [estatistica] ocupacao atualizada de DSM-2B: 1 aluno(s) matriculado(s)
```
