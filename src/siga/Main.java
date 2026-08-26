package siga;

/**
 * Ponto de entrada da aplicação e demonstração das classes do SIGA.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SIGA - Sistema de Gestão Acadêmica Simplificado ===");
        System.out.println("Versão REFATORADA (Aula 1 - POO Aplicada)\n");

        // 1. Instanciação com construtores e estado protegido
        Aluno a1 = new Aluno("Maria Silva", "2026001", 8.5, true);
        Aluno a2 = new Aluno("João Souza", "2026002");
        Professor p1 = new Professor("Ana Pereira", "SP12345");

        // 2. Demonstração da proteção de integridade (validação de média)
        System.out.println("--- Teste de Integridade e Encapsulamento ---");
        try {
            System.out.println("Tentando atribuir média inválida (-5.0)...");
            a2.setMedia(-5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Proteção ativada: " + e.getMessage());
        }

        try {
            System.out.println("Tentando atribuir média inválida (15.0)...");
            a1.setMedia(15.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Proteção ativada: " + e.getMessage());
        }

        System.out.println("\n--- Dados dos Participantes ---");
        imprimirAluno(a1);
        imprimirAluno(a2);
        imprimirProfessor(p1);

        // 3. Demonstração de Composição/Agregação (Turma)
        System.out.println("\n--- Criação e Gestão de Turma ---");
        Turma turmaTP2 = new Turma("TP2-2026", "Técnicas de Programação II", p1);
        turmaTP2.matricularAluno(a1);
        turmaTP2.matricularAluno(a2);

        System.out.println("Turma: " + turmaTP2.getDisciplina() + " (" + turmaTP2.getCodigo() + ")");
        System.out.println("Professor Responsável: " + turmaTP2.getProfessor().getNome());
        System.out.println("Alunos Matriculados (" + turmaTP2.getQuantidadeAlunos() + "):");

        for (Aluno aluno : turmaTP2.getAlunos()) {
            System.out.println(" - " + aluno.getNome() + " (RA: " + aluno.getMatricula() + ")");
        }
    }

    private static void imprimirAluno(Aluno aluno) {
        System.out.println("Aluno: " + aluno.getNome()
                + " | Matrícula: " + aluno.getMatricula()
                + " | Média: " + aluno.getMedia()
                + " | Ativo: " + (aluno.isAtivo() ? "sim" : "não"));
    }

    private static void imprimirProfessor(Professor professor) {
        System.out.println("Professor: " + professor.getNome()
                + " | SIAPE: " + professor.getSiape()
                + " | Ativo: " + (professor.isAtivo() ? "sim" : "não"));
    }
}