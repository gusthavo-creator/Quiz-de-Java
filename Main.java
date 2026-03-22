import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Cabecalho cabecalho = new Cabecalho(
                "UNIFAN - Centro Universitário Alfredo Nasser",
                "Gusthavo Poncino Sousa Borges",
                "Engenharia de Software",
                "2",
                "Breno Pimenta",
                "Quiz de Conhecimentos Gerais"
        );

        cabecalho.exibir();

        Questao[] questoes = new Questao[15];

        questoes[0] = new Questao(
                "1) Qual é a capital do Brasil?",
                "A) São Paulo",
                "B) Brasília",
                "C) Rio de Janeiro",
                "D) Salvador",
                "E) Curitiba",
                "B"
        );

        questoes[1] = new Questao(
                "2) Qual a montanha mais alta do mundo?",
                "A) Mauna Kea",
                "B) Dhaulagiri",
                "C) Monte Chimborazo",
                "D) Monte Everest",
                "E) Pico da Neblina",
                "D"
        );

        questoes[2] = new Questao(
                "3) Qual linguagem é usada neste trabalho?",
                "A) Java",
                "B) Python",
                "C) C#",
                "D) PHP",
                "E) Ruby",
                "A"
        );

        questoes[3] = new Questao(
                "4) Quem inventou a lâmpada?",
                "A) Graham Bell",
                "B) Steve Jobs",
                "C) Thomas Edison",
                "D) Henry Ford",
                "E) Santos Dumont",
                "C"
        );

        questoes[4] = new Questao(
                "5) Quantos ossos temos no nosso corpo?",
                "A) 126",
                "B) 206",
                "C) 18",
                "D) 300",
                "E) 200",
                "B"
        );

        questoes[5] = new Questao(
                "6) Que cidade brasileira é conhecida por chover todos os dias quase à mesma hora?",
                "A) São Paulo",
                "B) Joinville",
                "C) Belém",
                "D) Natal",
                "E) Rio de Janeiro",
                "C"
        );

        questoes[6] = new Questao(
                "7) Qual o nome do maior osso do corpo humano?",
                "A) Patela",
                "B) Tíbia",
                "C) Fêmur",
                "D) Falange",
                "E) Escápula",
                "C"
        );

        questoes[7] = new Questao(
                "8) Qual destes é um dispositivo de entrada?",
                "A) Teclado",
                "B) Monitor",
                "C) Impressora",
                "D) Caixa de som",
                "E) Projetor",
                "A"
        );

        questoes[8] = new Questao(
                "9) Qual destes é um sistema operacional?",
                "A) Word",
                "B) Excel",
                "C) PowerPoint",
                "D) Chrome",
                "E) Windows",
                "E"
        );

        questoes[9] = new Questao(
                "10) Qual o livro mais vendido no mundo a seguir à Bíblia?",
                "A) O Senhor dos Anéis",
                "B) Dom Quixote",
                "C) O Pequeno Príncipe",
                "D) Ela, a Feiticeira",
                "E) Um Conto de Duas Cidades",
                "B"
        );

        questoes[10] = new Questao(
                "11) Atualmente, quantos elementos químicos a tabela periódica possui?",
                "A) 113",
                "B) 109",
                "C) 108",
                "D) 118",
                "E) 92",
                "D"
        );

        questoes[11] = new Questao(
                "12) Quanto tempo a luz do Sol demora para chegar à Terra?",
                "A) 12 minutos",
                "B) 1 dia",
                "C) 12 horas",
                "D) 8 minutos",
                "E) 12 segundos",
                "D"
        );

        questoes[12] = new Questao(
                "13) Em que continente fica o Brasil?",
                "A) América do Sul",
                "B) Europa",
                "C) Ásia",
                "D) África",
                "E) Oceania",
                "A"
        );

        questoes[13] = new Questao(
                "14) Qual a altura da rede de vôlei nos jogos masculino e feminino?",
                "A) 2,4m para ambos",
                "B) 2,5m e 2,0m",
                "C) 1,8m e 1,5m",
                "D) 2,45m e 2,15m",
                "E) 2,43m e 2,24m",
                "E"
        );

        questoes[14] = new Questao(
                "15) Qual símbolo usamos para comentário de uma linha em Java?",
                "A) <!-- -->",
                "B) ##",
                "C) **",
                "D) @@",
                "E) //",
                "E"
        );

        int acertos = 0;

        for (int i = 0; i < questoes.length; i++) {
            questoes[i].exibirQuestao();

            System.out.print("Digite sua resposta (A-E): ");
            String resposta = entrada.nextLine().trim();

            if (questoes[i].verificarResposta(resposta)) {
                System.out.println("Resposta correta!");
                acertos++;
            } else {
                System.out.println("Resposta errada!");
            }

            System.out.println();
        }

        int erros = questoes.length - acertos;
        double porcentagem = (acertos * 100.0) / questoes.length;

        System.out.println("====================================");
        System.out.println("QUIZ FINALIZADO");
        System.out.println("Total de acertos: " + acertos);
        System.out.println("Total de erros: " + erros);
        System.out.println("Porcentagem: " + porcentagem + "%");
        System.out.println("====================================");

        entrada.close();
    }
}