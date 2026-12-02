```mermaid
classDiagram
    class Painel {
        +montar()
    }

    class PainelAluno
    class PainelProfessor
    class PainelCoordenador
    class PainelSecretaria

    PainelAluno ..|> Painel
    PainelProfessor ..|> Painel
    PainelCoordenador ..|> Painel
    PainelSecretaria ..|> Painel

    class CriadorPainel {
        +montarPainel()
        #criarPainel()
    }

    class CriadorPainelAluno
    class CriadorPainelProfessor
    class CriadorPainelCoordenador
    class CriadorPainelSecretaria

    CriadorPainelAluno --|> CriadorPainel
    CriadorPainelProfessor --|> CriadorPainel
    CriadorPainelCoordenador --|> CriadorPainel
    CriadorPainelSecretaria --|> CriadorPainel

    CriadorPainelAluno ..> PainelAluno
    CriadorPainelProfessor ..> PainelProfessor
    CriadorPainelCoordenador ..> PainelCoordenador
    CriadorPainelSecretaria ..> PainelSecretaria

    class FabricaPainel {
        +criar(tipoUsuario)
    }

    class GerenciadorLogin {
        -fabricaPainel
        +montarPainel(tipoUsuario)
        +montarPainel(criador)
    }

    GerenciadorLogin --> FabricaPainel
    GerenciadorLogin --> CriadorPainel
```