public class Questao {

    String pergunta;
    String alternativaA;
    String alternativaB;
    String alternativaC;
    String alternativaD;
    String alternativaE;
    String respostaCorreta;

    public Questao(String pergunta, String alternativaA, String alternativaB,
                   String alternativaC, String alternativaD, String alternativaE,
                   String respostaCorreta) {
        this.pergunta = pergunta;
        this.alternativaA = alternativaA;
        this.alternativaB = alternativaB;
        this.alternativaC = alternativaC;
        this.alternativaD = alternativaD;
        this.alternativaE = alternativaE;
        this.respostaCorreta = respostaCorreta;
    }

    public void exibirQuestao() {
        System.out.println(pergunta);
        System.out.println(alternativaA);
        System.out.println(alternativaB);
        System.out.println(alternativaC);
        System.out.println(alternativaD);
        System.out.println(alternativaE);
    }

    public boolean verificarResposta(String respostaUsuario) {
        return respostaCorreta.equalsIgnoreCase(respostaUsuario.trim());
    }
}