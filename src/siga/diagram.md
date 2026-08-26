## Diagrama de Classes do Domínio

```mermaid
classDiagram
    direction TB

    class Pessoa {
        <<abstract>>
        -String nome
        -boolean ativo
        +getNome() String
        +setNome(String nome) void
        +isAtivo() boolean
        +setAtivo(boolean ativo) void
    }

    class Aluno {
        -String matricula
        -double media
        +getMatricula() String
        +setMatricula(String matricula) void
        +getMedia() double
        +setMedia(double media) void
    }

    class Professor {
        -String siape
        +getSiape() String
        +setSiape(String siape) void
    }

    class Turma {
        -String codigo
        -String disciplina
        -Professor professor
        -List~Aluno~ alunos
        +getCodigo() String
        +setCodigo(String codigo) void
        +getDisciplina() String
        +setDisciplina(String disciplina) void
        +getProfessor() Professor
        +setProfessor(Professor professor) void
        +getAlunos() List~Aluno~
        +matricularAluno(Aluno aluno) void
        +desmatricularAluno(Aluno aluno) void
        +getQuantidadeAlunos() int
    }

    Pessoa <|-- Aluno : herança ("é um")
    Pessoa <|-- Professor : herança ("é um")
    Turma "1" --> "1" Professor : professor responsável
    Turma "1" o-- "0..*" Aluno : matriculados ("tem muitos")
```
