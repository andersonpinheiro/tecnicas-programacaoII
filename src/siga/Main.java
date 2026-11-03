package siga;

/**
 * Demonstra a aplicação dos padrões comportamentais Strategy e Observer (Aula 12).
 *
 * - Strategy: cada percentual de desconto existe em uma única classe de política
 *   (SemDesconto, DescontoBolsista, DescontoServidor, DescontoEgresso), injetada
 *   na Matricula e compartilhada pelo GeradorBoleto sem nenhum condicional.
 * - Observer: as reações à matrícula são ouvintes registrados no PublicadorMatricula,
 *   com cópia defensiva e isolamento de falhas por ouvinte.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Aula 12: Strategy e Observer (Refatorado) ===");

        Aluno bolsista = new Aluno("2024001", "Maria Silva");
        bolsista.setBolsista(true);

        Aluno servidor = new Aluno("2024002", "Joao Souza");
        servidor.setServidor(true);

        Aluno egresso = new Aluno("2024003", "Ana Pereira");
        egresso.setEgresso(true);

        Aluno regular = new Aluno("2024004", "Carlos Almeida");

        double valorBase = 800.00;
        GeradorBoleto gerador = new GeradorBoleto();

        System.out.println();
        System.out.println("1) Politicas de desconto injetadas via Strategy (Etapas 2 e 3)");
        Matricula[] matriculas = {
            new Matricula(bolsista, "DSM-2A", new DescontoBolsista()),
            new Matricula(servidor, "DSM-2A", new DescontoServidor()),
            new Matricula(egresso,  "DSM-2A", new DescontoEgresso()),
            new Matricula(regular,  "DSM-2A", new SemDesconto())
        };

        for (Matricula m : matriculas) {
            System.out.printf("   %-14s matricula (%s): R$ %.2f%n",
                    m.getAluno().getNome(),
                    m.getPoliticaDesconto().getDescricao(),
                    m.calcularValor(valorBase));
            gerador.emitir(m, valorBase);
        }
        System.out.println("   >> CORRECAO: Ana Pereira paga R$ 720,00 tanto na matricula quanto no boleto!");

        System.out.println();
        System.out.println("2) Reacoes desacopladas com Observer e isolamento de falhas (Etapas 4 e 5)");
        PublicadorMatricula publicador = new PublicadorMatricula();
        publicador.registrar(new NotificadorEmail());
        publicador.registrar(new PainelVagas());
        publicador.registrar(new AvisoCoordenacao());
        publicador.registrar(new RegistroAuditoria());
        // Etapa 5: quinta reação adicionada com apenas uma classe nova e uma linha de registro
        publicador.registrar(new EstatisticaOcupacao());

        FachadaMatricula fachada = new FachadaMatricula(publicador);

        System.out.println("   Matriculando Maria Silva em DSM-2A:");
        fachada.matricular(bolsista, "DSM-2A", new DescontoBolsista());

        System.out.println();
        System.out.println("   Matriculando Ana Pereira em DSM-2B (mesmo com falha no AvisoCoordenacao, a auditoria e a estatistica continuam):");
        fachada.matricular(egresso, "DSM-2B", new DescontoEgresso());
    }
}
