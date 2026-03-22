public class Cabecalho {

    String faculdade;
    String aluno;
    String curso;
    String periodo;
    String professor;
    String tema;

    public Cabecalho(String faculdade, String aluno, String curso, String periodo, String professor, String tema) {
        this.faculdade = faculdade;
        this.aluno = aluno;
        this.curso = curso;
        this.periodo = periodo;
        this.professor = professor;
        this.tema = tema;
    }

    public void exibir() {
        System.out.println("====================================");
        System.out.println("FACULDADE: " + faculdade);
        System.out.println("ALUNO: " + aluno);
        System.out.println("CURSO: " + curso);
        System.out.println("PERÍODO: " + periodo);
        System.out.println("PROFESSOR: " + professor);
        System.out.println("TEMA: " + tema);
        System.out.println("====================================");
    }
}