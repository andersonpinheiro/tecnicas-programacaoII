# ADR-001: Separação em Camadas com Interface DAO e Validação Centralizada no Serviço

- **Status:** Aceita
- **Data:** 2026-09-30 (consolidado na documentação final em 2026-12-02)
- **Módulos afetados:** `siga-dao-aula7/`, `siga-crud-aula8/`

## Contexto

Na evolução do SIGA entre as Aulas 7 e 8, surgiram dois problemas estruturais ligados à persistência e às regras de domínio:

1. Na Aula 7, a classe `ServicoMatricula` misturava regra de negócio (validação de média) com montagem direta de comandos SQL sobre `BancoSimulado`, violando os princípios SRP e DIP e impedindo a execução de regras sem acoplamento à camada de dados.
2. Na Aula 8, o CRUD de `Aluno` apresentava três deslizes concretos:
   - a validação da média estava duplicada entre `Main` (aceitando até `100`) e `ServicoAluno` (aceitando até `10`), gerando divergência silenciosa;
   - `AlunoDAOMemoria.listarTodos()` devolvia diretamente a referência da `List<Aluno>` interna, permitindo mutações externas fora do DAO;
   - `AlunoDAOMemoria.remover(String)` não verificava se a matrícula existia, falhando em silêncio.

## Decisão

Adotar uma arquitetura em três camadas explícitas (**Apresentação** → **Serviço** → **Acesso a Dados**):

1. Definir a interface `AlunoDAO` estritamente na linguagem do domínio (`inserir`, `buscarPorMatricula`, `listarTodos`, `atualizar`, `remover`), sem termos de SQL ou detalhes de banco de dados.
2. Injetar `AlunoDAO` via construtor na camada de serviço (`ServicoMatricula` e `ServicoAluno`), aplicando Inversão de Dependência (DIP).
3. Centralizar todas as validações de domínio (nome obrigatório, matrícula obrigatória e média no intervalo fechado `[0.0, 10.0]`) exclusivamente em `ServicoAluno.validar(Aluno)`, deixando a camada de apresentação (`Main`) responsável apenas por traduzir exceções em mensagens ao usuário.
4. Garantir encapsulamento e falha ruidosa em `AlunoDAOMemoria`, devolvendo cópia defensiva (`new ArrayList<>(armazem)`) em `listarTodos()` e lançando exceções explícitas em inserções duplicadas, atualizações ou remoções de matrículas inexistentes.

## Alternativa Descartada

**Persistência acoplada à entidade ou ao serviço (estilo Active Record / SQL direto no serviço):**
Considerou-se manter os métodos de gravação diretamente na entidade `Aluno` ou na própria classe de serviço (`ServicoAluno`), sem criar a interface `AlunoDAO`.

Essa alternativa foi descartada por três motivos objetivos:
- acopla a regra acadêmica ao mecanismo físico de armazenamento, impedindo trocar a implementação em memória (`AlunoDAOMemoria`) por banco relacional (JDBC) sem alterar o serviço;
- viola o Princípio da Responsabilidade Única (SRP), dando à entidade ou ao serviço dois motivos distintos para mudar (regras acadêmicas e estrutura de armazenamento);
- dificulta o isolamento de testes unitários da camada de serviço sem infraestrutura real de banco de dados.

## Consequências

### Positivas
- Regras de domínio (como a faixa válida de média `[0.0, 10.0]`) passam a ter **uma única fonte de verdade**, eliminando divergências entre telas e serviços.
- A troca de persistência (como demonstrado na Aula 7 entre `AlunoDAOMemoria` e `AlunoDAOBancoSimulado`) ocorre sem alterar uma linha do serviço.
- O estado interno do DAO fica protegido contra modificações indevidas externas e erros de matrícula inexistente passam a ser reportados explicitamente.

### Negativas / Trade-offs
- Aumenta a quantidade de arquivos e a indireção (interface + implementação + serviço) para operações simples de CRUD.
- A cópia defensiva em `listarTodos()` cria uma nova instância de lista a cada chamada (custo desprezível para o volume atual, mas relevante se a base crescer sem paginação).
