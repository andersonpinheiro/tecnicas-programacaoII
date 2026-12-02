package siga;

/**
 * DESLIZE 3 — a camada de apresentação conhece as SEIS classes do subsistema
 * e, pior, conhece a ORDEM correta de chamá-las, que é regra de negócio.
 *
 * CORREÇÃO: Após aplicar o Facade, esta classe perde o papel de "orquestradora" 
 * e passa a ter a Responsabilidade Única de lidar com a UI (aqui representada
 * por imprimir no console). Ela delega a complexidade à Fachada.
 */
public class TelaMatricula {

    private final FachadaMatricula fachada;

    public TelaMatricula(FachadaMatricula fachada) {
        this.fachada = fachada;
    }

    public void aoClicarEmMatricular(String matricula, String cpf, String codigoTurma) {
        try {
            fachada.realizarMatricula(matricula, cpf, codigoTurma);
            System.out.println("   [tela] Matrícula realizada com sucesso para: " + matricula);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("   [tela] Erro: " + e.getMessage());
        }
    }
}
