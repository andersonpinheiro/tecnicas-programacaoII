# SIGA - Resolução da Atividade (Padrão DAO)

## 1. Diagnóstico do Código Inicial

Ao examinar o código original disponibilizado na classe `ServicoMatricula`, diagnostiquei três problemas severos de acoplamento e engenharia de software:

### 1. Violação do Princípio da Responsabilidade Única (SRP)
O método `matricular()` não estava apenas validando os dados da entidade `Aluno` (se a média é negativa ou maior que dez, que é sua única responsabilidade real), ele também estava montando strings cruas de SQL (`INSERT INTO aluno...`). Isso significava que a classe possuía dois motivos óbvios para mudar: se a regra acadêmica do SIGA se alterasse, ou se o nome da coluna da tabela do banco de dados mudasse, o que a tornava altamente frágil.

### 2. Violação do Princípio da Inversão de Dependência (DIP)
Em vez de depender de abstrações (interfaces), o `ServicoMatricula` invocava os métodos estáticos da ferramenta de persistência diretamente (`BancoSimulado.executar()`). Como as classes de alto nível (Regra de Negócio) dependiam das de baixo nível (Banco), testar e alterar a tecnologia era impossível sem corromper o sistema.

### 3. Duplicação de Lógica SQL
As interações diretas com o driver do banco forçaram o desenvolvimento a espalhar comandos SQL por diversos métodos. As queries presentes em `gerarRelatorio()` duplicam informações (nomes de tabelas e campos) já exigidos no `INSERT`. Qualquer alteração estrutural no banco de dados obrigaria uma caça aos bugs por dezenas de arquivos no sistema inteiro.
