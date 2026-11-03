# SIGA — Padrões Comportamentais II: Template Method e State

**Técnicas de Programação II (TP2) · Aula 13** — CST em Desenvolvimento de Software Multiplataforma · Fatec de Porto Ferreira

Este repositório contém a entrega da atividade prática da Aula 13, aplicando os padrões comportamentais **Template Method** (esqueleto invariante de emissão de documentos acadêmicos) e **State** (ciclo de vida da matrícula orientado a estados).

---

## 🔍 Etapa 1: Diagnóstico do Rito Duplicado e da Inversão de Ordem

No código inicial, as três classes de documentos acadêmicos (`HistoricoEscolar`, `DeclaracaoVinculo` e `AtestadoFrequencia`) repetiam manualmente o mesmo rito de **5 passos**:
1. Validar se o aluno está regular (`!aluno.isRegular()`);
2. Montar o cabeçalho institucional (`FATEC DE PORTO FERREIRA...`);
3. Montar o corpo específico do documento;
4. Montar o rodapé com data de emissão (e assinatura digital);
5. Registrar a emissão em `LogAcademico.registrar(...)`.

### Ponto Exato da Inversão (`DeclaracaoVinculo`)
Na classe `DeclaracaoVinculo`, o passo 5 foi colocado **na primeira linha do método `emitir(Aluno)`**, antes do passo 1 (validação):
```java
LogAcademico.registrar("DECLARACAO", aluno); // Executado ANTES de validar se o aluno é regular!
if (!aluno.isRegular()) {
    throw new IllegalStateException("Aluno irregular: " + aluno.getMatricula());
}
```

### Consequência Observável
Quando se tentava emitir uma declaração de vínculo para o aluno irregular **João Souza (`2024002`)**, a exceção `IllegalStateException` impedia a geração do documento, mas **o registro `DECLARACAO - 2024002` já havia sido gravado em `LogAcademico`**, deixando rastro de auditoria de um documento que nunca foi emitido.

---

## 📄 Etapas 2 e 3: Padrão Template Method nos Documentos Acadêmicos

### Solução Aplicada
1. Criada a classe abstrata [`DocumentoAcademico`](src/siga/DocumentoAcademico.java) contendo o método-template **`public final String emitir(Aluno aluno)`**:
   - Por ser `final`, o compilador impede que qualquer subclasse sobrescreva o rito ou inverta a ordem dos passos (`validar` $\rightarrow$ `cabecalho` $\rightarrow$ `corpo` $\rightarrow$ `rodape` $\rightarrow$ `registrarEmissao`).
   - O cabeçalho e o rodapé existem agora em **um único lugar** do projeto.
2. Adicionado o método gancho (*hook*) `protected boolean exigeAssinatura()`, que retorna `true` por padrão.
3. Convertidas as três classes em subclasses enxutas de `DocumentoAcademico`:
   - [`HistoricoEscolar`](src/siga/HistoricoEscolar.java): implementa apenas `corpo(Aluno)` e `getTipoLog()`.
   - [`DeclaracaoVinculo`](src/siga/DeclaracaoVinculo.java): implementa apenas `corpo(Aluno)` e `getTipoLog()`, herdando a validação antes do log (o aluno irregular `2024002` não deixa mais rastro no log).
   - [`AtestadoFrequencia`](src/siga/AtestadoFrequencia.java): além do `corpo(Aluno)`, sobrescreve o gancho `exigeAssinatura()` retornando `false`, dispensando a assinatura digital sem duplicar o rodapé.

---

## 🔄 Etapas 4 e 5: Padrão State no Ciclo de Vida da Matrícula

### Solução Aplicada (Etapa 4)
1. Criada a interface [`EstadoMatricula`](src/siga/EstadoMatricula.java) e as classes de estado iniciais:
   - [`PreMatriculada`](src/siga/PreMatriculada.java): transita para `Confirmada` (ao confirmar) ou `Cancelada` (ao cancelar).
   - [`Confirmada`](src/siga/Confirmada.java): transita para `Trancada` (ao trancar), `Cancelada` (ao cancelar) ou `Concluida` (ao concluir).
   - [`Trancada`](src/siga/Trancada.java): transita de volta para `Confirmada` (ao confirmar) ou para `Cancelada` (ao cancelar).
   - [`Cancelada`](src/siga/Cancelada.java): estado terminal (rejeita novas transições com `IllegalStateException`).
2. Na classe [`Matricula`](src/siga/Matricula.java), o atributo `String situacao` e todas as cadeias de `if / else` foram substituídos por `private EstadoMatricula estado = new PreMatriculada()`. Os métodos públicos (`confirmar()`, `trancar()`, `cancelar()`, `concluir()`) possuem **uma única linha cada**, delegando ao estado atual.

### Diferença Fundamental entre State (Aula 13) e Strategy (Aula 12)
Em [`PreMatriculada`](src/siga/PreMatriculada.java) (e em [`Confirmada`](src/siga/Confirmada.java) / [`Trancada`](src/siga/Trancada.java)), encontramos a linha que distingue o **State** do **Strategy**:
```java
matricula.mudarPara(new Confirmada());
```
- No **Strategy** (Aula 12), uma política de desconto (`DescontoBolsista`, `DescontoEgresso`) apenas recebe o valor base, calcula e devolve o resultado — **uma estratégia não conhece as outras estratégias e jamais trocaria a política ativa dentro de `Matricula`**.
- No **State** (Aula 13), **os estados conhecem os estados seguintes do ciclo de vida e executam ativamente a transição** no contexto (`matricula.mudarPara(...)`), mudando o comportamento da própria `Matricula` para as próximas chamadas.

### Medição do Ganho ao Acrescentar o Estado `Concluida` (Etapa 5)
- **Como seria na versão inicial (com `if / else` sobre `String`):** Para adicionar o estado `"CONCLUIDA"` e impedir que uma matrícula concluída fosse confirmada, trancada ou cancelada, seria obrigatório abrir a classe `Matricula` e **alterar todos os métodos existentes (`confirmar`, `trancar`, `cancelar`)**, além de criar a transição de conclusão — violando o Princípio Aberto/Fechado (OCP) e arriscando quebrar regras já testadas.
- **Com o padrão State aplicado:** Para acrescentar o estado `Concluida` a partir de `Confirmada`, o acréscimo da regra de negócio custou **2 arquivos de estado**:
  1. Criar a nova classe [`Concluida.java`](src/siga/Concluida.java) (com todas as regras do novo estado concentradas em um só lugar);
  2. Atualizar [`Confirmada.java`](src/siga/Confirmada.java) para realizar a transição `matricula.mudarPara(new Concluida())` (sem tocar em `PreMatriculada`, `Trancada` ou `Cancelada`).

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
=== SIGA - Aula 13: Template Method e State (Refatorado) ===

1) Emissao de documentos via Template Method (Etapas 2 e 3)
   [log] HISTORICO emitido para 2024001
     FATEC DE PORTO FERREIRA
     Sistema de Gestao Academica
     ---
     HISTORICO ESCOLAR
     Maria Silva
     Carga horaria cumprida: 560h
     ---
     Emitido em 2026-11-03
     Assinado digitalmente pela secretaria academica.

   [log] DECLARACAO emitido para 2024001
     FATEC DE PORTO FERREIRA
     Sistema de Gestao Academica
     ---
     DECLARACAO DE VINCULO
     Declaramos que Maria Silva possui vinculo ativo com esta instituicao.
     ---
     Emitido em 2026-11-03
     Assinado digitalmente pela secretaria academica.

   [log] ATESTADO emitido para 2024001
     FATEC DE PORTO FERREIRA
     Sistema de Gestao Academica
     ---
     ATESTADO DE FREQUENCIA
     Maria Silva
     ---
     Emitido em 2026-11-03

2) Tentativa de emitir Declaracao de Vinculo para aluno IRREGULAR
   [erro] Aluno irregular: 2024002
   >> CORRECAO: como emitir() e final em DocumentoAcademico, a validacao
      sempre ocorre antes do log. O aluno irregular 2024002 NAO deixou rastro!
      Registros no log: [HISTORICO - 2024001, DECLARACAO - 2024001, ATESTADO - 2024001]

3) Ciclo de vida da matricula com o padrao State (Etapas 4 e 5)
   situacao inicial: PRE_MATRICULADA
   apos confirmar:   CONFIRMADA
   apos trancar:     TRANCADA
   apos confirmar:   CONFIRMADA
   apos cancelar:    CANCELADA
   [erro] Nao e possivel confirmar uma matricula CANCELADA

4) Transicao para o novo estado Concluida (Etapa 5)
   situacao antes:   CONFIRMADA
   apos concluir:    CONCLUIDA
   [erro ao cancelar matricula concluida] Nao e possivel cancelar uma matricula CONCLUIDA
```
