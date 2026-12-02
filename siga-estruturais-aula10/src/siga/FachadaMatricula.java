package siga;

/**
 * Padrão Facade: ponto único de orquestração para o fluxo completo de matrícula.
 *
 * <p>Encapsula os seis colaboradores do subsistema ({@link ValidadorCpf}, {@link AlunoDAO},
 * {@link ControleVagas}, {@link CalculadoraDesconto}, {@link MatriculaDAO} e
 * {@link NotificadorEmail}) e garante a ordem correta das etapas de negócio.</p>
 */
public class FachadaMatricula {

    private final ValidadorCpf validadorCpf;
    private final AlunoDAO alunoDAO;
    private final ControleVagas controleVagas;
    private final CalculadoraDesconto calculadoraDesconto;
    private final MatriculaDAO matriculaDAO;
    private final NotificadorEmail notificador;

    /**
     * Cria a fachada recebendo todos os colaboradores do subsistema de matrícula.
     *
     * @param validadorCpf componente responsável pela validação sintática do CPF
     * @param alunoDAO repositório consultado para localizar o aluno pela matrícula
     * @param controleVagas componente que verifica disponibilidade e reserva vagas por turma
     * @param calculadoraDesconto componente que define o percentual de desconto aplicável
     * @param matriculaDAO repositório onde a nova matrícula é persistida
     * @param notificador serviço responsável pelo envio da confirmação por e-mail
     */
    public FachadaMatricula(ValidadorCpf validadorCpf, AlunoDAO alunoDAO,
                            ControleVagas controleVagas,
                            CalculadoraDesconto calculadoraDesconto,
                            MatriculaDAO matriculaDAO,
                            NotificadorEmail notificador) {
        this.validadorCpf = validadorCpf;
        this.alunoDAO = alunoDAO;
        this.controleVagas = controleVagas;
        this.calculadoraDesconto = calculadoraDesconto;
        this.matriculaDAO = matriculaDAO;
        this.notificador = notificador;
    }

    /**
     * Orquestra a efetivação de uma matrícula na ordem obrigatória de negócio:
     * valida CPF, localiza o aluno, verifica vaga na turma, calcula desconto,
     * persiste a matrícula, reserva a vaga e envia a confirmação.
     *
     * @param matricula código da matrícula do aluno previamente importado no {@link AlunoDAO}
     * @param cpf CPF do responsável ou aluno no formato esperado pelo {@link ValidadorCpf}
     * @param codigoTurma código identificador da turma de destino (ex.: {@code "DSM-2A"})
     * @throws IllegalArgumentException se o {@code cpf} for rejeitado pelo {@link ValidadorCpf}
     * @throws IllegalStateException se o aluno não for encontrado ou se não houver vaga em {@code codigoTurma}
     */
    public void realizarMatricula(String matricula, String cpf, String codigoTurma) {
        if (!validadorCpf.valido(cpf)) {
            throw new IllegalArgumentException("CPF inválido.");
        }
        Aluno aluno = alunoDAO.buscarPorMatricula(matricula);
        if (aluno == null) {
            throw new IllegalStateException("Aluno não encontrado: " + matricula);
        }
        if (!controleVagas.haVaga(codigoTurma)) {
            throw new IllegalStateException("Turma sem vagas: " + codigoTurma);
        }

        double desconto = calculadoraDesconto.calcular(aluno);
        Matricula nova = new Matricula(aluno, codigoTurma, desconto);

        matriculaDAO.inserir(nova);
        controleVagas.reservar(codigoTurma);
        notificador.enviarConfirmacao(aluno, nova);

        System.out.println("   [fachada] Matrícula realizada: " + nova);
    }
}
