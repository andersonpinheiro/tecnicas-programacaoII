package siga;

public class FabricaPainel {

    public Painel criar(String tipoUsuario) {
        switch (tipoUsuario.toUpperCase()) {
            case "ALUNO":
                return new PainelAluno();
            case "PROFESSOR":
                return new PainelProfessor();
            case "COORDENADOR":
                return new PainelCoordenador();
            default:
                throw new IllegalArgumentException("Perfil desconhecido: " + tipoUsuario);
        }
    }
}
