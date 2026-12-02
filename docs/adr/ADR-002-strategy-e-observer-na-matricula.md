# ADR-002: Políticas de Desconto via Strategy e Reações à Matrícula via Observer com Isolamento de Falhas

- **Status:** Aceita
- **Data:** 2026-11-03 (consolidado na documentação final em 2026-12-02)
- **Módulos afetados:** `siga-comportamentais-aula12/` (com base conceitual em `siga-solid-aula3/` e `siga-estruturais-aula10/`)

## Contexto

No módulo de matrículas do SIGA (`siga-comportamentais-aula12`), dois problemas de evolução provocavam defeitos observáveis em execução:

1. **Divergência no cálculo de desconto:** a mesma cadeia `if / else if` sobre atributos booleanos do `Aluno` existia em `Matricula.calcularValor` e em `GeradorBoleto.calcularValorDoBoleto`. Quando a política de egresso (10%) foi adicionada à matrícula, o gerador de boletos não foi atualizado, fazendo a aluna egressa **Ana Pereira (`2024003`)** pagar R\$ 720,00 na matrícula e R\$ 800,00 no boleto.
2. **Acoplamento e cascata de falhas nas reações:** `FachadaMatricula.matricular` chamava sequencialmente quatro reações concretas (`NotificadorEmail`, `PainelVagas`, `AvisoCoordenacao` e `RegistroAuditoria`). Toda nova reação obrigava a editar a fachada, e a falha proposital em `AvisoCoordenacao` interrompia o fluxo antes que `RegistroAuditoria` fosse executado.

## Decisão

1. **Padrão Strategy para descontos:** criar a interface `PoliticaDesconto` (`aplicar(double)` e `getDescricao()`) e quatro classes concretas (`SemDesconto`, `DescontoBolsista`, `DescontoServidor`, `DescontoEgresso`), garantindo cada percentual em um único lugar. `Matricula` recebe a política pronta via construtor e `GeradorBoleto` delega o cálculo para a própria `Matricula`.
2. **Padrão Observer com isolamento de falhas para reações:** manter na `FachadaMatricula` apenas a orquestração dos passos essenciais (criar e armazenar a matrícula) e delegar as reações a `PublicadorMatricula`. Cada reação implementa `OuvinteMatricula`. Em `PublicadorMatricula.publicar(Matricula)`, iterar sobre uma **cópia defensiva** da lista de ouvintes e envolver cada chamada em `try / catch (RuntimeException)`, registrando a falha sem interromper os demais ouvintes.

## Alternativa Descartada

1. **Seleção de desconto via `if/else` ou `switch` interno em `Matricula` (ou em um `enum` central):**
   Considerou-se criar as quatro classes de desconto, mas deixar o construtor de `Matricula` inspecionar `aluno.isBolsista()`, `aluno.isServidor()` e `aluno.isEgresso()` para instanciar a política correta.
   - *Por que foi descartada:* apenas deslocaria a cadeia condicional para o construtor da entidade, mantendo `Matricula` acoplada a todas as políticas concretas e violando o Princípio Aberto/Fechado (OCP) sempre que uma nova categoria de desconto surgisse.
2. **Propagação direta de exceções no `PublicadorMatricula` (sem `try / catch` por ouvinte):**
   Considerou-se deixar qualquer exceção lançada por um ouvinte abortar o laço `for` de notificação e subir até o chamador.
   - *Por que foi descartada:* no domínio de eventos pós-matrícula, a indisponibilidade de um observador auxiliar (como o serviço de aviso à coordenação) é uma falha local daquele observador e não pode impedir o registro obrigatório de auditoria nem a atualização de estatísticas.

## Consequências

### Positivas
- Elimina completamente a divergência entre matrícula e boleto: qualquer política de desconto existe em uma única classe e vale para ambos os pontos.
- Novas reações (como `EstatisticaOcupacao`) exigem apenas criar uma classe implementando `OuvinteMatricula` e registrá-la no publicador, sem alterar uma linha de `FachadaMatricula`.
- A falha de um ouvinte é registrada de forma visível e isolada, garantindo que os ouvintes subsequentes (especialmente `RegistroAuditoria`) continuem executando.

### Negativas / Trade-offs
- Quem instancia `Matricula` passa a ter a responsabilidade de escolher e fornecer a instância adequada de `PoliticaDesconto`.
- A execução síncrona e em ordem de registro dos ouvintes significa que, embora falhas sejam isoladas, ouvintes lentos ainda bloqueiam o retorno de `matricular` até concluírem (em um sistema real, reações externas migrariam para filas assíncronas).
