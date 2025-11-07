import java.util.Scanner;

public class InvestigacaoCrime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] perguntas = {
                "Telefonou para a vítima? (sim/nao)",
                "Esteve no local do crime? (sim/nao)",
                "Mora perto da vítima? (sim/nao)",
                "Devia para a vítima? (sim/nao)",
                "Já trabalhou com a vítima? (sim/nao)",
                "Foi vista nas proximidades no dia do crime? (sim/nao)",
                "Possui algum objeto da vítima? (sim/nao)",
                "Tentou fugir após o crime? (sim/nao)"
        };

        int respostasPositivas = 0;

        for (String pergunta : perguntas) {
            System.out.println(pergunta);
            String resposta = scanner.nextLine().trim().toLowerCase();

            if (resposta.equals("sim")) {
                respostasPositivas++;
            }
        }

        String classificacao;

        if (respostasPositivas == 2) {
            classificacao = "Suspeita";
        } else if (respostasPositivas == 3 || respostasPositivas == 4) {
            classificacao = "Cúmplice";
        } else if (respostasPositivas == 5) {
            classificacao = "Assassino";
        } else {
            classificacao = "Inocente";
        }

        System.out.println("\nQuantidade de respostas positivas: " + respostasPositivas);
        System.out.println("Classificação: " + classificacao);

        scanner.close();
    }
}
