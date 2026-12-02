# SIGA — Sistema de Gestão Acadêmica Simplificado (Projeto Integrador TP2)

**Disciplina:** Técnicas de Programação II (TP2) · CST em Desenvolvimento de Software Multiplataforma  
**Instituição:** Fatec de Porto Ferreira  
**Autor:** Anderson Pinheiro  
**Repositório:** `https://github.com/andersonpinheiro/tecnicas-programacaoII`

---

## 1. O que é o sistema?

O **SIGA (Sistema de Gestão Acadêmica Simplificado)** é um sistema acadêmico desenvolvido em **Java (JDK 17+)** de forma incremental ao longo do semestre de Técnicas de Programação II. Este repositório consolida toda a evolução do projeto — da modelagem orientada a objetos inicial e refatoração SOLID até a camada DAO/CRUD e os padrões de projeto GoF (Criacionais, Estruturais e Comportamentais) — preservando o histórico completo de commits de cada aula.

---

## 2. Para que serve?

O SIGA atende às operações essenciais de uma secretaria acadêmica em ambiente de console, servindo como laboratório arquitetural para resolver problemas reais de manutenção e crescimento de software:

- cadastrar, consultar, listar, alterar e excluir alunos com validação centralizada de regras acadêmicas;
- calcular mensalidades e emitir boletos consistentes conforme políticas de desconto (bolsista, servidor, egresso, regular);
- integrar dados de um sistema legado da secretaria (`SecretariaLegadoWS`) sem modificá-lo;
- orquestrar matrículas validando CPF, aluno, vagas, desconto, persistência e notificações desacopladas;
- gerar relatórios com características combináveis (cabeçalho, numeração, marca d'água) e percorrer grades curriculares hierárquicas sem verificações de tipo;
- emitir documentos acadêmicos (histórico, declaração de vínculo, atestado de frequência) sob um rito imutável e controlar o ciclo de vida da matrícula por estados.

---

## 3. Como compilar, executar e gerar a documentação Javadoc

### Pré-requisitos

- **Java Development Kit (JDK) 17 ou superior** (`java -version`, `javac -version` e `javadoc -version`).

### Compilação e execução (exemplo principal: CRUD e Camada de Serviço — Aula 8)

A partir da raiz do repositório clonado:

```bash
cd siga-crud-aula8
mkdir -p bin
javac -encoding UTF-8 -d bin src/siga/*.java
java -cp bin siga.Main
```

O mesmo padrão funciona literalmente para qualquer outro módulo listado na seção 4. Por exemplo, para executar o módulo de **Strategy e Observer (Aula 12)** a partir da raiz:

```bash
cd siga-comportamentais-aula12
mkdir -p bin
javac -encoding UTF-8 -d bin src/siga/*.java
java -cp bin siga.Main
```

Para executar o módulo de **Template Method e State (Aula 13)** a partir da raiz:

```bash
cd siga-comportamentais-ii-aula13
mkdir -p bin
javac -encoding UTF-8 -d bin src/siga/*.java
java -cp bin siga.Main
```

### Geração do Javadoc (sem erros)

Para gerar e validar o Javadoc de contrato das interfaces e serviços públicos (exemplos para os módulos de CRUD/DAO, SOLID e Comportamentais, a partir da raiz):

```bash
javadoc -encoding UTF-8 -charset UTF-8 -d docs/javadoc/crud siga-crud-aula8/src/siga/*.java
javadoc -encoding UTF-8 -charset UTF-8 -d docs/javadoc/solid siga-solid-aula3/src/siga/*.java
javadoc -encoding UTF-8 -charset UTF-8 -d docs/javadoc/comportamentais siga-comportamentais-aula12/src/siga/*.java
```

> A pasta `docs/javadoc/` é ignorada no `.gitignore` para não versionar arquivos HTML gerados.

---

## 4. O que o sistema já faz?

Cada aula prática consolidada neste repositório entrega um módulo compilável e executável de forma independente:

| Pasta | Aula | Conceitos / Padrões Aplicados | O que o módulo executa |
|---|---|---|---|
| [`siga-projeto-inicial-aula2/`](siga-projeto-inicial-aula2/) | Aula 2 | Encapsulamento, Herança, Composição | Base inicial de `Pessoa`, `Aluno`, `Professor`, `Turma` e `Matricula`. |
| [`siga-solid-aula3/`](siga-solid-aula3/) | Aula 3 | SOLID (SRP, OCP, DIP) | Separa formatação/gravação/e-mail de relatório, abstrai `Desconto` e `MatriculaRepositorio` (com falha explícita se sem repositório). |
| [`siga-factory-aula5/`](siga-factory-aula5/) | Aula 5 | Simple Factory e Factory Method | Cria painéis por perfil (`Aluno`, `Professor`, `Coordenador`, `Secretaria`) sem `if/else` com `new` no login. |
| [`siga-criacional-aula6/`](siga-criacional-aula6/) | Aula 6 | Abstract Factory, Builder e Singleton | Garante famílias coerentes MySQL/PostgreSQL, monta consultas fluentes com `ConsultaBuilder` e centraliza `AcessoDados`. |
| [`siga-dao-aula7/`](siga-dao-aula7/) | Aula 7 | Padrão DAO + DIP | Extrai SQL de `ServicoMatricula` para `AlunoDAO` e demonstra troca entre `AlunoDAOMemoria` e `AlunoDAOBancoSimulado`. |
| [`siga-crud-aula8/`](siga-crud-aula8/) | Aula 8 | CRUD completo + Camada de Serviço | Implementa C/R/U/D completo em `AlunoDAOMemoria` (cópia defensiva e validação de existência), validação única em `ServicoAluno` e tratamento de exceções em `Main`. |
| [`siga-estruturais-aula10/`](siga-estruturais-aula10/) | Aula 10 | Adapter e Facade | Adapta `SecretariaLegadoWS` via `FonteDeAlunos`/`AdaptadorSecretariaLegado` (corrigindo situação `"a"`/`"A"`) e move 6 colaboradores da tela para `FachadaMatricula`. |
| [`siga-estruturais-ii-aula11/`](siga-estruturais-ii-aula11/) | Aula 11 | Decorator e Composite | Substitui subclasses combinatórias de relatório por decoradores empilháveis e unifica `Disciplina`/`Modulo` em `ItemCurricular` sem `instanceof` (incluindo 3º nível). |
| [`siga-comportamentais-aula12/`](siga-comportamentais-aula12/) | Aula 12 | Strategy e Observer | Injeta `PoliticaDesconto` em `Matricula`/`GeradorBoleto` e desacopla 5 reações via `PublicadorMatricula` com isolamento de falhas. |
| [`siga-comportamentais-ii-aula13/`](siga-comportamentais-ii-aula13/) | Aula 13 | Template Method e State | Garante ordem invariante de emissão em `DocumentoAcademico.emitir` (`final`) com gancho de assinatura e implementa ciclo de vida da matrícula em 5 estados (`PreMatriculada` até `Concluida`). |

---

## Diagrama de Projeto (Mermaid — Etapa 2)

**Pergunta de projeto que este diagrama responde:**  
*Como a arquitetura em camadas de `siga-crud-aula8` separa a camada de apresentação, a validação de regras de domínio e o armazenamento em memória, impedindo que a apresentação viole a faixa de média ou altere diretamente a coleção interna do DAO?*

```mermaid
sequenceDiagram
    actor Usuario as Camada de Apresentação (Main)
    participant Servico as ServicoAluno
    participant DAO as AlunoDAO (interface)
    participant Memoria as AlunoDAOMemoria

    Note over Usuario,Memoria: Fluxo 1 — Cadastro com validação centralizada no domínio
    Usuario->>Servico: cadastrar(aluno)
    Servico->>Servico: validar(aluno) [nome/matrícula obrigatórios e média em 0.0..10.0]
    alt Dados inválidos
        Servico-->>Usuario: lança IllegalArgumentException
    else Dados válidos
        Servico->>DAO: inserir(aluno)
        DAO->>Memoria: verificar duplicidade de matrícula
        alt Matrícula já cadastrada
            Memoria-->>Usuario: lança IllegalStateException
        else Matrícula inédita
            Memoria->>Memoria: armazem.add(aluno)
            Memoria-->>Usuario: cadastro concluído
        end
    end

    Note over Usuario,Memoria: Fluxo 2 — Listagem protegida por cópia defensiva
    Usuario->>Servico: listar()
    Servico->>DAO: listarTodos()
    DAO->>Memoria: new ArrayList<>(armazem)
    Memoria-->>Usuario: cópia independente da lista (mutações externas não afetam o armazem)
```

---

## Contratos Documentados em Javadoc (Etapa 3)

As interfaces e os métodos públicos de serviço do repositório foram documentados como **contratos** (`@param`, `@return`, `@throws`), explicitando pré-condições, faixas válidas, unidades e valores de borda que o nome do método sozinho não revela. Exemplos diretos que podem ser verificados no código:

- [`ServicoAluno.cadastrar(Aluno)`](siga-crud-aula8/src/siga/ServicoAluno.java): especifica que o `aluno` não pode ser nulo, que nome e matrícula não podem estar em branco, que a média precisa estar no intervalo fechado `[0.0, 10.0]` e diferencia `IllegalArgumentException` (dados inválidos) de `IllegalStateException` (matrícula já existente).
- [`AlunoDAO.listarTodos()`](siga-crud-aula8/src/siga/AlunoDAO.java): promete devolver uma **cópia defensiva** (nunca `null` e isolada de mutações externas na coleção interna).
- [`PublicadorMatricula.publicar(Matricula)`](siga-comportamentais-aula12/src/siga/PublicadorMatricula.java): garante iteração sobre cópia defensiva dos ouvintes e isolamento de `RuntimeException` por observador, para que a falha de um não interrompa os demais.
- [`DocumentoAcademico.emitir(Aluno)`](siga-comportamentais-ii-aula13/src/siga/DocumentoAcademico.java): declara o contrato `final` de ordem imutável (validação antes do registro em `LogAcademico`), garantindo que alunos irregulares não deixem rastro no log.
- [`Desconto.aplicar(double)`](siga-solid-aula3/src/siga/Desconto.java) e [`PoliticaDesconto.aplicar(double)`](siga-comportamentais-aula12/src/siga/PoliticaDesconto.java): especificam a unidade monetária (reais — R\$) e a expectativa de valor base não negativo (`>= 0.0`).

---

## Decisões Arquiteturais — ADRs (Etapa 4)

Os registros de decisão arquitetural (incluindo contexto, decisão, **alternativa descartada** e consequências) estão versionados em `docs/adr/`:

- [ADR-001 — Separação em Camadas com Interface DAO e Validação Centralizada no Serviço](docs/adr/ADR-001-camada-dao-e-servico-centralizado.md)
- [ADR-002 — Políticas de Desconto via Strategy e Reações à Matrícula via Observer com Isolamento de Falhas](docs/adr/ADR-002-strategy-e-observer-na-matricula.md)

---

## 5. O que ainda não está pronto e limitações conhecidas

Em linha com a transparência técnica esperada na entrega final, estas são as limitações reais do sistema no estado atual:

1. **Ausência de persistência real em banco de dados (SGBD/JDBC):** todas as implementações concretas de DAO (`AlunoDAOMemoria`, `MatriculaDAOMemoria`, `BancoSimulado`, `GravadorMySQL`) operam apenas em memória RAM ou simulam a saída no console. Ao encerrar o programa, os registros cadastrados são perdidos.
2. **Ausência de suíte de testes automatizados (JUnit / Aula 14):** o repositório não possui testes unitários automatizados nem relatório de cobertura; a validação funcional depende da execução manual das classes `Main` e da conferência das saídas impressas no console.
3. **Módulos independentes por aula (sem aplicativo unificado ou interface web/GUI):** cada padrão e refatoração evoluiu em sua própria pasta (`siga-solid-aula3`, `siga-crud-aula8`, `siga-estruturais-aula10`, etc.), compartilhando o domínio SIGA, mas sem integração em um único menu interativo, banco compartilhado ou API HTTP.
4. **Integrações externas simuladas:** serviços como `SecretariaLegadoWS`, `NotificadorEmail`, `AvisoCoordenacao` e `LogAcademico` não realizam chamadas de rede, envio real de SMTP nem persistência de logs em disco.
5. **Ausência de controle de concorrência:** as coleções em memória (`ArrayList`, `HashMap`) não são *thread-safe*, pois o sistema foi projetado para execução monothread em console.

---

## Evidência da Etapa 5 — Commit Conjunto (Código + Documentação)

Para demonstrar a prática de manter código e documentação sincronizados no mesmo passo de versionamento (evitando documentação obsoleta):

- **Commit conjunto (código + Javadoc de contrato + documentação):** `__COMMIT_ETAPA5_HASH__`
- **Quantidade de arquivos alterados no commit:** `__COMMIT_ETAPA5_ARQUIVOS__` arquivos (contendo interfaces e serviços `.java` atualizados com contratos Javadoc e melhorias de validação/falha explícita junto com este `README.md` e o `siga-solid-aula3/README.md`).
- **Como verificar localmente:**
  ```bash
  git show --stat __COMMIT_ETAPA5_HASH__
  ```
