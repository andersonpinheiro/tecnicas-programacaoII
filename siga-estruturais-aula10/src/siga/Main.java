package siga;

/**
 * Demonstra os três deslizes acontecendo. Execute e observe a saída:
 * é dela que partem as etapas da ficha de atividade prática.
 */
public class Main {

    public static void main(String[] args) {
        SecretariaLegadoWS servicoLegado = new SecretariaLegadoWS();
        AlunoDAO alunoDAO = new AlunoDAOMemoria();
        
        // Padrão Adapter
        FonteDeAlunos adaptador = new AdaptadorSecretariaLegado(servicoLegado);

        System.out.println("=== SIGA — Aula 10: Adapter e Facade (Refatorado) ===");

        System.out.println();
        System.out.println("1) Importação a partir do sistema legado via Adapter");
        ImportadorAlunos importador = new ImportadorAlunos(adaptador, alunoDAO);
        System.out.println("   Alunos importados: " + importador.importar());
        System.out.println("   Situação segundo o importador:");
        for (Aluno aluno : alunoDAO.listarTodos()) {
            System.out.println("     " + aluno);
        }

        System.out.println();
        System.out.println("2) O mesmo dado, consumido por outro trecho do sistema via Adapter");
        new RelatorioSituacao(adaptador).imprimir();
        System.out.println("   >> CORREÇÃO: a aluna 2024003 aparece idêntica em ambos!");

        System.out.println();
        System.out.println("3) Matrícula orquestrada pela Fachada");
        Aluno bolsista = alunoDAO.buscarPorMatricula("2024001");
        bolsista.setBolsista(true);

        FachadaMatricula fachada = new FachadaMatricula(
                new ValidadorCpf(),
                alunoDAO,
                new ControleVagas(),
                new CalculadoraDesconto(),
                new MatriculaDAOMemoria(),
                new NotificadorEmail());

        TelaMatricula tela = new TelaMatricula(fachada);

        tela.aoClicarEmMatricular("2024001", "123.456.789-09", "DSM-2A");
        tela.aoClicarEmMatricular("2024002", "111", "DSM-2A");
        tela.aoClicarEmMatricular("2024009", "123.456.789-09", "DSM-2A");
        tela.aoClicarEmMatricular("2024004", "123.456.789-09", "DSM-2B");
        System.out.println("   >> CORREÇÃO: a tela conhece apenas a Fachada e foca apenas em UI.");

        System.out.println();
        System.out.println("Atividade refatorada com sucesso!");
    }
}
